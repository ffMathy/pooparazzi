package com.ffmathy.pooparazzi.phone.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.ffmathy.pooparazzi.core.Core
import com.ffmathy.pooparazzi.core.data.EntryRepository
import com.ffmathy.pooparazzi.core.model.isRunning
import com.ffmathy.pooparazzi.core.model.isSleep
import com.ffmathy.pooparazzi.core.settings.Appearance
import com.ffmathy.pooparazzi.core.settings.SettingsRepository
import com.ffmathy.pooparazzi.phone.account.Accounts
import com.ffmathy.pooparazzi.phone.account.AppAccounts
import com.ffmathy.pooparazzi.phone.account.BackupConsent
import com.ffmathy.pooparazzi.phone.account.MemoryConsent
import com.ffmathy.pooparazzi.phone.account.NoAccounts
import com.ffmathy.pooparazzi.phone.account.WelcomePrefs
import com.ffmathy.pooparazzi.phone.account.WelcomeStore
import com.ffmathy.pooparazzi.phone.launch.AppLink
import com.ffmathy.pooparazzi.phone.launch.AppLinkInbox
import com.ffmathy.pooparazzi.phone.launch.HomeLaunch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** The inputs of the app-wide Appearance rule (DESIGN_SPEC §8.1) that come from data. */
data class AppearanceInputs(val appearance: Appearance, val sleepRunning: Boolean)

/**
 * App-level state: the Appearance setting and whether a sleep runs for any baby (Auto dims for naps while any baby is
 * asleep, BABIES_AND_BACKUP §2.3), and the launch a widget or
 * notification asked for. [appearance] is null until the stores have answered, which keeps the splash on screen so
 * the first frame already has the right theme.
 */
class AppViewModel(
    repository: EntryRepository,
    private val settings: SettingsRepository,
    private val accounts: Accounts = NoAccounts,
    private val welcomeSeen: WelcomeStore = WelcomeStore.Seen,
    private val links: AppLinkInbox = AppLinkInbox(),
    private val consent: BackupConsent = MemoryConsent(),
) : ViewModel() {
    val appearance: StateFlow<AppearanceInputs?> = combine(
        settings.settings.map { it.appearance }.distinctUntilChanged(),
        repository.observeAllEntries().map { entries -> entries.any { it.isSleep && it.isRunning } }.distinctUntilChanged(),
    ) { appearance, sleepRunning -> AppearanceInputs(appearance, sleepRunning) }
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    private val pendingLaunch = MutableStateFlow<HomeLaunch?>(null)

    /** A deep link (widget, notification) that Home has not handled yet. Survives configuration changes. */
    val launch: StateFlow<HomeLaunch?> = pendingLaunch.asStateFlow()

    private val showWelcome = MutableStateFlow(accounts.available && accounts.user.value == null && !welcomeSeen.seen)

    /**
     * The first-run Welcome (BABIES_AND_BACKUP §3.1): once per phone, only in builds with accounts and while nobody is
     * signed in. Decided when the app starts, so it never appears in the middle of a session.
     */
    val welcome: StateFlow<Boolean> = showWelcome.asStateFlow()

    init {
        if (showWelcome.value) {
            // Signing in on the Welcome screen answers it.
            viewModelScope.launch {
                accounts.user.first { it != null }
                finishWelcome()
            }
        } else if (accounts.available && !welcomeSeen.seen) {
            // Signed in already (an update of a phone that has an account): nothing to ask any more.
            welcomeSeen.seen = true
        }
    }

    /** Someone is signed in: an invite waiting for it goes to the join confirmation. */
    val signedIn: StateFlow<Boolean> = accounts.user.map { it != null }.distinctUntilChanged()
        .stateIn(viewModelScope, SharingStarted.Eagerly, accounts.user.value != null)

    /**
     * The signed-in account has not agreed to the backup on this phone yet: the consent screen comes before everything
     * else (BABIES_AND_BACKUP §3.6), and nothing is uploaded until it is answered.
     */
    val consentNeeded: StateFlow<Boolean> = combine(accounts.user, consent.agreed) { user, agreed -> user != null && user.uid !in agreed }
        .distinctUntilChanged()
        .stateIn(viewModelScope, SharingStarted.Eagerly, accounts.user.value.let { it != null && it.uid !in consent.agreed.value })

    private val babyAsked = MutableStateFlow(welcomeSeen.babyAsked)

    /**
     * The first run's "Your baby" screen (BABIES_AND_BACKUP §2.4): the first baby's name and birth date, both optional.
     * It comes after the Welcome and the consent, once per phone, and only on a fresh start: nothing logged yet and one
     * baby with neither a name nor a birth date (a phone that already has a log, or babies restored from the family's
     * backup, is not asked). Null until the log and settings have loaded, which keeps the splash on screen.
     */
    val babyIntro: StateFlow<Boolean?> = combine(
        showWelcome,
        consentNeeded,
        babyAsked,
        settings.settings,
        repository.observeAllEntries().map { it.isEmpty() }.distinctUntilChanged(),
    ) { welcome, consentNeeded, asked, settings, nothingLogged ->
        val baby = settings.babies.singleOrNull()
        !welcome && !consentNeeded && !asked && nothingLogged && baby != null && baby.name.isBlank() && baby.born == null
    }.distinctUntilChanged().stateIn(viewModelScope, SharingStarted.Eagerly, null)

    private val introSeen = MutableStateFlow(welcomeSeen.introSeen)

    /**
     * The first run's introduction (a skippable tour of how to use the app): after the Welcome, the consent and the
     * "Your baby" screen, once per phone, and only while nothing is logged yet (a phone that already has a log, after
     * an update or a restore, is not shown it; Settings › About › Introduction shows it at any time). Null until the
     * log and settings have loaded, which keeps the splash on screen.
     */
    val intro: StateFlow<Boolean?> = combine(
        showWelcome,
        consentNeeded,
        babyIntro,
        introSeen,
        repository.observeAllEntries().map { it.isEmpty() }.distinctUntilChanged(),
    ) { welcome, consentNeeded, babyIntro, seen, nothingLogged ->
        if (babyIntro == null) null else !welcome && !consentNeeded && !babyIntro && !seen && nothingLogged
    }.distinctUntilChanged().stateIn(viewModelScope, SharingStarted.Eagerly, null)

    init {
        // A log on this phone answers the first run: a phone that has one (an update, a restore, a log from the widget
        // or the watch) is never asked, and deleting its last entry later doesn't bring "Your baby" or the introduction
        // back in place of the delete's receipt and Undo.
        val log = repository.observeAllEntries()
        viewModelScope.launch {
            log.first { it.isNotEmpty() }
            if (!babyAsked.value) finishBabyIntro()
            if (!introSeen.value) finishIntro()
        }
    }

    /** The introduction was finished or skipped: not shown again on its own on this phone. */
    fun finishIntro() {
        welcomeSeen.introSeen = true
        introSeen.value = true
    }

    /** The "Your baby" screen was answered (its Continue or Skip): not asked again on this phone. */
    fun finishBabyIntro() {
        welcomeSeen.babyAsked = true
        babyAsked.value = true
    }

    /** An invite link waiting to be joined (BABIES_AND_BACKUP §3.5), until it is or is put aside. */
    val invite: StateFlow<String?> = links.invite

    /** An email sign-in link waiting for the Account (or Welcome) screen to take it (§3.3). */
    val emailLink: StateFlow<String?> = links.emailLink

    /** An App Link of the website opened the app. */
    fun openLink(link: AppLink) = links.post(link)

    /** The invite was joined or put aside. */
    fun inviteHandled() = links.inviteHandled()

    /** The Welcome was answered: signed in, or "Continue without an account". Not asked again on this phone. */
    fun finishWelcome() {
        welcomeSeen.seen = true
        showWelcome.value = false
    }

    fun request(launch: HomeLaunch) {
        pendingLaunch.value = launch
    }

    /**
     * [launch] for [babyId] (a widget set to another baby than the current one): that baby becomes the current one
     * first, so Home and the sheet it opens are that baby's from the start.
     */
    fun request(launch: HomeLaunch, babyId: String?) {
        if (babyId == null) return request(launch)
        viewModelScope.launch {
            if (settings.current().babies.any { it.id == babyId }) settings.selectBaby(babyId)
            request(launch)
        }
    }

    /** Home has handled [launch] (a newer request is kept). */
    fun consume(launch: HomeLaunch) {
        pendingLaunch.compareAndSet(launch, null)
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY])
                AppViewModel(
                    Core.repository, Core.settings, AppAccounts.accounts, WelcomePrefs(app), AppLinkInbox.shared, AppAccounts.consent,
                )
            }
        }
    }
}

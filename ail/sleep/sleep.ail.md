# Sleep on the phone

One button on Home starts a sleep, the same button ends it. Each tap brings up
a receipt that says what was logged and when, moves that time back if the
parent was late, and takes the tap back with Undo.

Written from the running app (Robolectric, a fresh install, 2026-11-27), the
design documents and the phone app's code. Times in the scenarios are the
phone's own clock, written as the phone writes them (12- or 24-hour, as it is
set).

```
sleep.ail.md                    Sleep: the sleep button, the guard and the cooldown
start-sleep/start-sleep.ail.md  StartSleep: Start sleep, its receipt, nudges, Undo and Edit
wake-up/wake-up.ail.md          WakeUp: Woke up, its receipt, a cancelled sleep, Undo
```

```ail
node Sleep : flow   level: 2-experience
  why   A parent should log when the baby fell asleep and woke up with one tap of
        one hand, in the dark, and be able to fix a late or wrong tap at once.   <- Pooparazzi
  what
    The sleep button starts a sleep while the baby is awake and ends it while a sleep runs; each tap brings up a receipt.
    Scenario: a second tap within two seconds changes nothing
      Given a sleep started a second ago, its receipt closed with Done
      When the parent taps Woke up
      Then the sleep keeps running and the sleep button still reads "Woke up"
      And the notice reads "Asleep" over "Already asleep since" the sleep's start
      And two seconds later the notice is gone
  how
    decide one button toggles: Start sleep while awake, Woke up while a sleep runs; at most one sleep runs
      because the core requirement is to "register start and stop actions for sleeping" with one tap (DESIGN_SPEC §1)
    decide for two seconds after a tap on the sleep button, another tap changes nothing and the notice says what is already true ("Already asleep since …", "Already awake since …")
      because a double tap must never toggle a sleep twice (DESIGN_SPEC §11); the notice makes the refusal visible, as no rule is silent (§4.4)
    decide right after a receipt closes, Home ignores taps on the sleep button for 600 ms, without a notice
      because a double tap must never land on a different target (DESIGN_SPEC §5.9, §11)
    decide a sleep's length is counted in whole clock minutes, from its start's minute to its end's (or to now while it runs): 4:20 PM to 4:41 PM reads 21m whatever the seconds, and "less than a minute" or "just now" within the same minute
      because a range such as "12:40 – 13:27" must always read 47m next to its own times (core/…/model/EntryExtensions.kt)
    decide a minute asleep counts once in a day's sleep, however many sleeps cover it: Today, History, Statistics, the widget and the notifications join sleeps that overlap before counting, so a day never holds more sleep than it is long
      because sleeps from the other device or the backup are merged even when they overlap, so a night logged on both the phone and the watch counted twice, and a sleep left running for days stacked 24 hours a day on top of the real ones (Statistics showed "2d 13t" of sleep) (pull request #101; core/…/domain/SleepMinutes.kt, DailyCounts.kt)
    decide once, after its first merge with the watch, the phone deletes the copies of a sleep: two sleeps of one baby that share at least half of the longer one are the same sleep, and one is kept, an ended one before a running one, then the earliest start, then the first by id; the deletions reach the watch and the backup like any other, and sleeps that overlap less (a nap inside a sleep that ran on for days) are left to fix by hand
      because before sleeps on top of each other were refused, the same sleep could be logged on both devices, and every copy counted (pull request #102; V1_ADDITIONS §1; core/…/domain/DuplicateSleeps.kt, core/…/Core.kt)
    decide the sleep button is one control whose label changes: "Start sleep", or "Woke up" while asleep, spoken "Woke up, end sleep"; it exposes no on/off state
      because the label already says what a tap does (DESIGN_SPEC §9.4)
  look
    Home's sleep button: full width inside gutter.phone, size.toggle, radius.button, fill sleep.container with the moon icon
      and "Start sleep" in type.headlineSmall sleep.on.container; while asleep fill sleep.lit with a 2dp sleep.strong border,
      the wake icon and "Woke up"; its shape never changes with its state
    The notice: in place of Today, a card of fill color.notice with radius.notice, the moon icon in sleep.strong and "Asleep"
      in type.titleMedium color.text, and under it the guard line in type.dataMedium sleep.text
  copy
    toggle.start        "Start sleep"
    toggle.end          "Woke up"
    toggle.spoken.end   "Woke up, end sleep"
    notice.asleep       "Asleep"
    guard.asleep        "Already asleep since {time}"
    guard.awake         "Already awake since {time}"
  children  StartSleep, WakeUp
  sources
    docs/design/DESIGN_SPEC.md §1 (the core requirement), §3.3.1 (the Sleep toggle, the notice card, Home states and
      interactions), §4.4 (rules), §5.9 (cooldowns), §5.12 (timing), §9.4, §11 (decisions)
    driven on Robolectric (the real MainActivity, a fresh install with the first run skipped), 2026-11-27: Woke up 1.5 s
      after Start sleep (the guard), and Woke up 0.7 s after Done (ignored: the cooldown)
    app/src/main/kotlin/com/ffmathy/pooparazzi/phone/ui/home/HomeViewModel.kt, the sleep toggle and the Home cooldown
    app/src/main/kotlin/com/ffmathy/pooparazzi/phone/ui/home/HomeModels.kt, HomeTimings (2 s guard, 600 ms cooldown)
    app/src/main/kotlin/com/ffmathy/pooparazzi/phone/ui/home/HomeButtons.kt, the toggle
    core/src/main/kotlin/com/ffmathy/pooparazzi/core/model/ClockMinutes.kt and EntryExtensions.kt, clock-minute durations;
      seen driving the app: a sleep nudged 20 minutes back, woken a few seconds later in the next minute, read "Slept 21m"
    pull request #101 "Count a minute of sleep once, however many sleeps cover it" (commit dc970b5)
    pull request #102 "Delete copies of a sleep once, on the phone at startup" (commit 7cf7b6a); both need sleeps merged
      by sync or the backup, which the checks here cannot make, so the core's own unit tests prove them
      (core/…/domain/DailyCountsTest.kt, DuplicateSleepsTest.kt; core/…/CoreTest.kt, data/RoomEntryRepositoryTest.kt)
```

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.roborazzi)
}

// The optional backup (docs/BACKEND.md): the Google services plugin turns app/google-services.json into resources
// (google_app_id, default_web_client_id …). Without the file the plugin stays off and the app builds and runs with
// accounts turned off; the code looks those resources up by name, so it compiles either way.
if (file("google-services.json").exists()) {
    apply(plugin = "com.google.gms.google-services")
}

/**
 * The Firebase project id from app/google-services.json, or null without the file. Its default Hosting site,
 * `<project_id>.web.app` (also `<project_id>.firebaseapp.com`), serves the invite and email sign-in links that open the
 * app (App Links, docs/BACKEND.md › App Links).
 */
val firebaseProjectId: String? = file("google-services.json").takeIf { it.exists() }?.let { json ->
    @Suppress("UNCHECKED_CAST")
    val info = (groovy.json.JsonSlurper().parse(json) as Map<String, Any?>)["project_info"] as Map<String, Any?>?
    (info?.get("project_id") as String?)?.trim()?.takeIf { it.matches(Regex("[a-z0-9-]+")) }
        ?: throw GradleException("app/google-services.json has no valid project_info.project_id")
}

android {
    // R class namespace (V1_ADDITIONS §7); the applicationId stays shared with the watch for the Data Layer.
    namespace = "com.ffmathy.pooparazzi.phone"
    compileSdk = 37
    defaultConfig {
        applicationId = "com.ffmathy.pooparazzi"
        minSdk = 30
        targetSdk = 36
        // One version base for both apps (root build script): the phone takes base * 10, the watch base * 10 + 1.
        versionCode = rootProject.extra["pooparazzi.versionBase"] as Int * 10
        versionName = rootProject.extra["pooparazzi.versionName"] as String
        // The App Links' host (src/appLinks/AndroidManifest.xml, merged only with a Firebase configuration).
        manifestPlaceholders["firebaseProjectId"] = firebaseProjectId.orEmpty()
    }
    signingConfigs {
        // The upload key from the root build script, when configured (CI); docs/RELEASING.md.
        @Suppress("UNCHECKED_CAST")
        (rootProject.extra["pooparazzi.uploadSigning"] as Map<String, String>?)?.let { upload ->
            create("upload") {
                storeFile = rootProject.file(upload.getValue("storeFile"))
                storePassword = upload.getValue("storePassword")
                keyAlias = upload.getValue("keyAlias")
                keyPassword = upload.getValue("keyPassword")
            }
        }
    }
    buildTypes {
        // The local Firebase emulators instead of a real project (FirebaseEmulators, docs/BACKEND.md › Running the app
        // against the emulators): debug builds only, from -Ppooparazzi.firebase.emulators=<host>; release builds never.
        debug {
            val emulators = providers.gradleProperty("pooparazzi.firebase.emulators").orElse("").get()
            require(emulators.matches(Regex("[A-Za-z0-9.:-]*"))) { "pooparazzi.firebase.emulators: host or host:authPort:firestorePort" }
            buildConfigField("String", "FIREBASE_EMULATORS", "\"$emulators\"")
        }
        release {
            buildConfigField("String", "FIREBASE_EMULATORS", "\"\"")
            // R8 and resource shrinking (the watch's fonts and unused Material resources stay out of the APK).
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            // The upload key when one is configured (CI, docs/RELEASING.md); otherwise the debug key, so a local
            // release build still installs for testing.
            signingConfig = signingConfigs.findByName("upload") ?: signingConfigs.getByName("debug")
        }
    }
    // The in-app language (Settings › Language, and the widgets and notifications that follow it) needs every
    // language in the install, not only the device's: no per-language splits in the app bundle.
    bundle { language { enableSplit = false } }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
        // The version shown in Settings › About.
        buildConfig = true
    }
    // The font licences shown in Settings › About › Font licences, packaged from the single copy in third_party/
    // (assets/fonts/*-OFL.txt).
    sourceSets.getByName("main").assets.directories.add(rootProject.file("third_party").path)
    // The AIL checks (ail.config.json): the end-to-end checks (checks/e2e) and the derived checks that picture each node
    // (checks/derived) drive the real app on Robolectric, like these tests.
    sourceSets.getByName("test").kotlin.directories.add(rootProject.file("checks/e2e").path)
    sourceSets.getByName("test").kotlin.directories.add(rootProject.file("checks/derived").path)
    // The live phone (tools/live/phone/LivePhone.kt): the app on Robolectric, kept running for a window to use
    // (scripts/ail/run-live.sh). Only that script runs it, with -Plive.dir.
    sourceSets.getByName("test").kotlin.directories.add(rootProject.file("tools/live/common").path)
    sourceSets.getByName("test").kotlin.directories.add(rootProject.file("tools/live/phone").path)
    testOptions {
        unitTests.isIncludeAndroidResources = true
        // Hermetic unit tests: Firebase never starts in them, even on a machine with app/google-services.json
        // (AppAccounts). Tests that need accounts install a fake.
        unitTests.all { it.systemProperty("pooparazzi.accounts.disabled", "true") }
        // Where an AIL derived check saves each scenario's last screen (scripts/ail/check.sh); empty: nowhere.
        val ailShots = providers.gradleProperty("ail.shots").orElse("").get()
        unitTests.all { it.systemProperty("ail.shots", ailShots) }
        // A derived check (checks/derived, class <Node>Shots) plays its node's scenarios again to picture them: only
        // ail runs it (scripts/ail/check.sh derived passes ail.derived), never the plain test task, so CI plays each
        // scenario once.
        val ailDerived = providers.gradleProperty("ail.derived").isPresent
        unitTests.all { if (!ailDerived) it.exclude("**/*Shots.class", "**/*Shots$*.class") }
        // The AIL checks (checks/, package …checks) play the real app in real time, and only ail runs them, through
        // scripts/ail/check.sh (which passes ail.checks), when something they test changed since they last passed.
        // The plain test task, CI's, and the screenshot recording that runs it, leave them out.
        val ailChecks = ailDerived || providers.gradleProperty("ail.checks").isPresent
        unitTests.all { if (!ailChecks) it.exclude("com/ffmathy/pooparazzi/checks/**") }
        val liveDir = providers.gradleProperty("live.dir").orElse("").get()
        unitTests.all {
            if (liveDir.isEmpty()) {
                it.exclude("com/ffmathy/pooparazzi/live/**")
            } else {
                it.systemProperty("live.dir", liveDir)
                it.systemProperty("live.port", providers.gradleProperty("live.port").orElse("47811").get())
                // The folder the live watch shares its Data Layer through, when one runs (tools/live/common).
                it.systemProperty("live.link", providers.gradleProperty("live.link").orElse("").get())
                it.outputs.upToDateWhen { false }
            }
        }
    }
}

// The watch's AIL checks (checks/e2e/watch, checks/derived/watch) drive the watch app: they are :wear's tests
// (wear/build.gradle.kts), never :app's.
tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    if (name.contains("UnitTest")) exclude("watch/**")
}

// The invite and email sign-in App Links exist only with a Firebase configuration: without one there is no site to
// open, and no intent filter is declared at all.
if (firebaseProjectId != null) {
    androidComponents {
        onVariants { variant -> variant.sources.manifests.addStaticManifestFile("src/appLinks/AndroidManifest.xml") }
    }
}

dependencies {
    implementation(project(":core"))
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.glance.appwidget)
    implementation(libs.glance.preview)
    debugImplementation(libs.glance.appwidget.preview)
    implementation(libs.androidx.work.runtime.ktx)
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.foundation)
    implementation(libs.compose.material3)
    implementation(libs.compose.ui.tooling.preview)
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)
    implementation(libs.firebase.firestore)
    implementation(libs.androidx.credentials)
    implementation(libs.androidx.credentials.play.services.auth)
    implementation(libs.googleid)
    implementation(libs.kotlinx.coroutines.play.services)
    // Settings › Watch › "Install on your watch": opens the Play Store on a watch without the app.
    implementation(libs.wear.interactions.remote)
    debugImplementation(libs.compose.ui.tooling)

    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
    testImplementation(libs.roborazzi)
    testImplementation(libs.roborazzi.compose)
    testImplementation(libs.roborazzi.junit.rule)
    testImplementation(libs.compose.ui.test.junit4)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.androidx.test.core)
    testImplementation(libs.androidx.work.testing)
    debugImplementation(libs.compose.ui.test.manifest)
}

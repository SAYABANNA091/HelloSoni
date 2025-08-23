// Top-level build file where you can add configuration options common to all sub-projects/modules.
// build.gradle.kts (Project level)
plugins {
    // It's good practice to use aliases from libs.versions.toml here too
    // For example, if you defined 'android-application' and 'kotlin-android' in your TOML:
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    // ... other plugins
}

// Generally, no 'dependencies' or 'android' block here for application projects.
// These go into the module-level build.gradle.kts.
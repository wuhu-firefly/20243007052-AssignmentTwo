plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.assignmenttwo"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.assignmenttwo"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity.ktx)
    implementation(libs.constraintlayout)

    // JUnit is used for the Leaderboard unit test in app/src/test.
    testImplementation(libs.junit)
}
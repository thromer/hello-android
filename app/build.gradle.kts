plugins {
    alias(libs.plugins.android.application)
}

repositories {
    mavenCentral()
    google()
}

dependencies {
    implementation(libs.guava)
    implementation("androidx.appcompat:appcompat:1.7.1")  // for theme in AndroidManifest.xml
    implementation("androidx.core:core-ktx:1.17.0")  // TODO needed ?
    // implementation("com.google.android.material:material:1.13.0")      // TODO needed?
}

/*
testing {
    suites {
        // Configure the built-in test suite
        val test by getting(JvmTestSuite::class) {
            // Use Kotlin Test test framework
            useKotlinTest("2.1.20")
        }
    }
}
*/

/*
// Apply a specific Java toolchain to ease working on different environments.
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}
*/

android {
    namespace = "org.righteffort.hello"
    compileSdk = 36
    // ...

    defaultConfig {
        applicationId = "org.righteffort.hello"
        minSdk = 24
	targetSdk  = 36
	versionCode = 1
	versionName = "0.1"
        // ...
    }

    // TODO will it build a debug release by default? or at least provide a target?
}


// TODO: Needed?
/*
// Apply a specific Java toolchain to ease working on different environments.
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}
*/

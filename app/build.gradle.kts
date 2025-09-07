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
    implementation("androidx.core:core-ktx:1.17.0")  // fixes jar version conflicts
}

android {
    namespace = "org.righteffort.hello"
    compileSdk = 36
    defaultConfig {
        applicationId = "org.righteffort.hello"
        minSdk = 24
	targetSdk  = 36
	versionCode = 1
	versionName = "0.1"
    }
}

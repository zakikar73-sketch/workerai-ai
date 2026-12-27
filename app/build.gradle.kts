plugins {
    id("com.android.application")
}
android {
    namespace = "com.example.mynotes"
    compileSdk = 33
    defaultConfig {
        applicationId = "com.example.mynotes"
        minSdk = 16
        targetSdk = 33
        versionCode = 1
        versionName = "1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_7
        targetCompatibility = JavaVersion.VERSION_1_7
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
}

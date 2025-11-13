plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.smartattendanceapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.smartattendanceapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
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
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    // Retrofit - for networking
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
// Gson Converter - to turn JSON into Java objects
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
}
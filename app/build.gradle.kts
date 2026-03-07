plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.androidstudio.pr29"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.androidstudio.pr29"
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

// OSMDroid
    implementation("org.osmdroid:osmdroid-android:6.1.14")

// Android Maps Utils like Compass & MyLocation
    implementation("org.osmdroid:osmdroid-mapsforge:6.1.14")


    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
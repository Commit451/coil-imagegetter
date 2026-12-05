plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.commit451.coilimagegetter.sample"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.commit451.coilimagegetter.sample"
        // appcompat 1.8 requires API 23; the library still supports API 21.
        minSdk = 23
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.commonmark)
    implementation(libs.kotlin.coroutines.okhttp)
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.okhttp)
    implementation(project(":coilimagegetter"))
}

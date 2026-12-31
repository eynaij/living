plugins {
    id("com.android.application")
}

android {
    namespace = "com.shixu"
    compileSdk = 36
    buildToolsVersion = "36.0.0"

    defaultConfig {
        applicationId = "com.shixu"
        minSdk = 26
        targetSdk = 36
        versionCode = 19
        versionName = "1.19"
    }

    // 固定签名：工程内自带 keystore，后续所有版本都用它，避免签名冲突
    signingConfigs {
        create("release") {
            storeFile = file("keystore/shixu-release.jks")
            storePassword = "shixu2026"
            keyAlias = "shixu"
            keyPassword = "shixu2026"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

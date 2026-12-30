plugins {
    id("com.android.application")
}

android {
    namespace = "com.shixu"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.shixu"
        minSdk = 26
        targetSdk = 36
        versionCode = 2
        versionName = "1.2"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // 使用调试证书签名，便于直接安装
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

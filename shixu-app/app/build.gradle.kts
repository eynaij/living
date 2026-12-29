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
        debug {
            isMinifyEnabled = false
        }
        release {
            isMinifyEnabled = false
            // 使用 debug 证书签名，方便直接安装体验
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    testOptions {
        unitTests.isIncludeAndroidResources = true
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.robolectric:robolectric:4.14.1")
}

tasks.withType<Test>().configureEach {
    systemProperty("robolectric.dependency.repo.url", "https://maven.aliyun.com/repository/central")
    systemProperty("robolectric.dependency.repo.id", "aliyun")
    systemProperty("http.proxyHost", "127.0.0.1")
    systemProperty("http.proxyPort", "18080")
    systemProperty("https.proxyHost", "127.0.0.1")
    systemProperty("https.proxyPort", "18080")
}

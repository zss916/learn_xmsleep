plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    //id("org.jetbrains.kotlin.android")
    //id("org.jetbrains.kotlin.plugin.serialization")
}

android {
    namespace = "org.xmsleep.app"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "org.xmsleep.app"
        minSdk = 28
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        // 只保留 arm64-v8a 架构以减小 APK 体积（现代设备都支持）
        /*ndk {
            abiFilters += listOf("arm64-v8a")
            debugSymbolLevel = "NONE"  // 禁用debug符号，避免strip警告
        }*/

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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    // Compose BOM
   // implementation(platform("androidx.compose:compose-bom:2024.12.01"))
   // implementation("androidx.compose.ui:ui")
   // implementation("androidx.compose.ui:ui-graphics")
   // implementation("androidx.compose.ui:ui-tooling-preview")
   // implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.compose.foundation:foundation")
    // Accompanist
    implementation("com.google.accompanist:accompanist-swiperefresh:0.34.0")
    implementation("com.google.accompanist:accompanist-permissions:0.36.0") // 保持 0.36.0，与我们的 Compose BOM 2024.12.01 兼容

    // AndroidX
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.core:core-splashscreen:1.0.1")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.navigation:navigation-compose:2.9.5")

    // Kotlin
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")

    // MaterialKolor - 动态主题色生成
    implementation("com.materialkolor:material-kolor:2.0.2")

    // Palette - 从图片提取主题色
    implementation("androidx.palette:palette-ktx:1.0.0")

    // Coil - 图片加载
    implementation("io.coil-kt:coil-compose:2.6.0")

    // Kotlin Serialization
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.0")

    // Lottie - 用于显示JSON动画（声音模块需要）
    implementation("com.airbnb.android:lottie:6.3.0")

    // ExoPlayer/Media3 - 用于无缝循环播放音频（声音模块需要）
    implementation("androidx.media3:media3-exoplayer:1.8.0")
    implementation("androidx.media3:media3-ui:1.8.0")
    implementation("androidx.media3:media3-common:1.8.0")

    // OkHttp - 用于网络请求和文件下载
    implementation("com.squareup.okhttp3:okhttp:4.12.0")

    // Gson - 用于JSON解析
    implementation("com.google.code.gson:gson:2.10.1")

    // Haze - 用于实现真正的毛玻璃效果（backdrop blur）
    implementation("dev.chrisbanes.haze:haze:1.1.0")
    implementation("dev.chrisbanes.haze:haze-materials:1.1.0")

    // Debug
    debugImplementation("androidx.compose.ui:ui-tooling")

    // Testing
   // testImplementation("junit:junit:4.13.2")
    testImplementation("io.mockk:mockk:1.13.8")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")

    // Android Testing
    /*androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    androidTestImplementation("androidx.test:runner:1.5.2")
    androidTestImplementation("androidx.test:rules:1.5.0")*/
}
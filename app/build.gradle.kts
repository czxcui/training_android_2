import java.io.FileInputStream
import java.util.Properties
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.czx4123"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.czx4123"
        minSdk = 22
        targetSdk = 33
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
    buildFeatures {
        viewBinding = true
    }

    // 确保加载 libs 目录下的 .so 文件
    sourceSets {
        getByName("main") {
            jniLibs.srcDirs("libs")
        }
    }

    // 1. 定义签名配置 (Kotlin DSL 写法)
    signingConfigs {
        create("release") {
            val keystorePropertiesFile = rootProject.file("keystore.properties")
            if (keystorePropertiesFile.exists()) {
                val keystoreProperties = Properties()
                keystoreProperties.load(FileInputStream(keystorePropertiesFile))

                storeFile = file(keystoreProperties["storeFile"] as String)
                storePassword = keystoreProperties["storePassword"] as String
                keyAlias = keystoreProperties["keyAlias"] as String
                keyPassword = keystoreProperties["keyPassword"] as String
            }
        }
    }

}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.constraintlayout)
    implementation(libs.vectordrawable)
    implementation(libs.lifecycle.livedata.ktx)
    implementation(libs.lifecycle.viewmodel.ktx)
    implementation(libs.navigation.fragment)
    implementation("com.github.AppIntro:AppIntro:6.3.1")
    implementation("com.github.bumptech.glide:glide:5.0.5")
    implementation("com.scwang.smart:refresh-layout-kernel:2.0.1") //核心必须依赖
    implementation("com.scwang.smart:refresh-header-classics:2.0.1") //经典刷新头
    implementation("com.scwang.smart:refresh-footer-classics:2.0.1") //经典加载
    implementation("com.scwang.smart:refresh-header-material:2.0.1") //谷歌刷新头
    implementation("com.scwang.smart:refresh-footer-ball:2.0.1")  //球脉冲加载
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.github.leonardoxh:retrofit2-livedata-adapter:1.1.2")
    implementation("io.github.cymchad:BaseRecyclerViewAdapterHelper:3.0.14")
    implementation("io.github.youth5201314:banner:2.2.3")
    implementation("com.just.agentweb:agentweb:4.1.3")
    implementation("com.nightonke:boommenu:2.1.1")
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")
    implementation("com.shuyu:GSYVideoPlayer:7.1.3")
    implementation("de.hdodenhof:circleimageview:3.1.0")

    implementation("io.github.bmob:android-sdk:4.1.0")
    implementation("io.reactivex.rxjava3:rxjava:3.1.9")
    implementation("io.reactivex.rxjava3:rxandroid:3.0.2")
    implementation("com.squareup.okhttp3:okhttp:4.8.1")
    implementation("com.squareup.okio:okio:2.2.2")
    implementation("com.google.code.gson:gson:2.8.5")

// 添加 MaterialCalendarView 库
    implementation("com.github.prolificinteractive:material-calendarview:2.0.1")
// 如果还没添加过 Threetenabp (用于处理日期的库), 建议添加，也可以直接用 java.util
    implementation("com.jakewharton.threetenabp:threetenabp:1.3.1")

    implementation(libs.activity)
    implementation(libs.legacy.support.v4)
    implementation(libs.recyclerview)
    implementation(libs.viewpager2)
    implementation(libs.androidx.navigation.ui)
    implementation(libs.androidx.cardview)
    implementation(files("libs\\BaiduLBS_Android.jar"))



    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
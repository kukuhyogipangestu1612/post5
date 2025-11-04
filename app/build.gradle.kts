plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // ✅ Tambahkan plugin KAPT (dibutuhkan untuk Room Database)
    id("kotlin-kapt")
}

android {
    namespace = "com.kukuh.post5"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.kukuh.post5"
        minSdk = 26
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
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    // Library bawaan Android
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    // ✅ RecyclerView untuk daftar postingan & story
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // ✅ Glide untuk menampilkan gambar dari galeri dengan mudah
    implementation("com.github.bumptech.glide:glide:4.16.0")
    kapt("com.github.bumptech.glide:compiler:4.16.0")

    // ✅ Room Database (buat simpan post ke database lokal)
    implementation("androidx.room:room-runtime:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")

    // ✅ Activity Result API (untuk ambil gambar dari galeri)
    implementation("androidx.activity:activity-ktx:1.9.2")

    // ✅ Lifecycle (untuk ViewModel dan LiveData, kalau dibutuhkan)
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")

    // ✅ Testing (bawaan)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

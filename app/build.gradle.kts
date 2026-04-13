plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-kapt")
}

repositories {
    google()
    mavenCentral()
}

android {
    namespace = "com.example.appforhr"
    compileSdk = 31

    defaultConfig {
        applicationId = "com.example.appforhr"
        minSdk = 26
        targetSdk = 31
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.0.5"
    }
}

dependencies {

    implementation("androidx.core:core-ktx:1.6.0")

    // Compose 1.0.5 (ТОЛЬКО Material2)
    implementation("androidx.compose.ui:ui:1.0.5")
    implementation("androidx.compose.material:material:1.0.5")
    implementation("androidx.compose.ui:ui-tooling-preview:1.0.5")
    debugImplementation("androidx.compose.ui:ui-tooling:1.0.5")

    implementation("androidx.activity:activity-compose:1.3.1")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.3.1")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.3.1")

    // Room 2.4.2 — последняя стабильная для Kotlin 1.5.31
    implementation("androidx.room:room-runtime:2.4.2")
    implementation("androidx.room:room-ktx:2.4.2")
    kapt("androidx.room:room-compiler:2.4.2")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.3")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.4.0")

    implementation("androidx.navigation:navigation-compose:2.4.0-alpha10")

    configurations.all {
        resolutionStrategy {
            force("org.jetbrains.kotlin:kotlin-stdlib:1.5.31")
            force("org.jetbrains.kotlin:kotlin-stdlib-jdk7:1.5.31")
            force("org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.5.31")
        }
    }

}

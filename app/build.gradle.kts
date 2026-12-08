plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "ec.edu.uteq.revistas"
    compileSdk {
        version = release(35)
    }

    defaultConfig {
        applicationId = "ec.edu.uteq.revistas"
        minSdk = 23
        targetSdk = 35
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
    // AppCompat + Material 3: interfaz de tarjetas institucional
    implementation(libs.appcompat)
    implementation(libs.material)

    // RecyclerView: listas dinámicas con tarjetas
    implementation(libs.recyclerview)

    // Volley: peticiones GET JSON a los servicios de la UTEQ
    implementation(libs.volley)

    // Glide: portadas de revistas y ediciones
    implementation(libs.glide)

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}

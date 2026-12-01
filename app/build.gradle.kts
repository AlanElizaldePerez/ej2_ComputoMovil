import groovy.json.JsonOutput

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("androidx.navigation.safeargs.kotlin")
}

fun propiedadHyrule(nombre: String): String = providers.gradleProperty("hyrule.$nombre").get()

android {
    namespace = "com.alanep.hyrulewiki"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.alanep.hyrulewiki"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        buildConfigField("String", "CORREO_DEMO", JsonOutput.toJson(propiedadHyrule("correoDemo")))
        buildConfigField("String", "CONTRASENA_DEMO", JsonOutput.toJson(propiedadHyrule("contrasenaDemo")))
        buildConfigField("String", "URL_API", JsonOutput.toJson(propiedadHyrule("urlApi")))
        buildConfigField("String", "JUEGO", JsonOutput.toJson(propiedadHyrule("juego")))
        buildConfigField("long", "ESPERA_SEGUNDOS", "${propiedadHyrule("esperaSegundos").toLong()}L")
    }

    androidResources {
        localeFilters += "en"
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        enable += "HardcodedText"
        fatal += "HardcodedText"
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    implementation("androidx.activity:activity-ktx:1.10.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.fragment:fragment-ktx:1.8.6")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7")
    implementation("androidx.navigation:navigation-fragment-ktx:2.8.9")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    implementation("com.github.bumptech.glide:glide:4.16.0")
}

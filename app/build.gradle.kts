/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.cupcake"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.cupcake"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
        freeCompilerArgs += "-opt-in=androidx.compose.material3.ExperimentalMaterial3Api"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.3"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2023.10.01"))
    implementation("androidx.activity:activity-compose:1.8.0")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.runtime:runtime")
    implementation("androidx.compose.runtime:runtime-livedata")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:${rootProject.extra["lifecycle_version"]}")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:${rootProject.extra["lifecycle_version"]}")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:${rootProject.extra["lifecycle_version"]}")
    implementation("androidx.lifecycle:lifecycle-viewmodel-savedstate:${rootProject.extra["lifecycle_version"]}")
    implementation("androidx.navigation:navigation-compose:2.7.4")


// -------------------------------
// 📦 Dependencias para pruebas instrumentadas (UI y navegación)
// -------------------------------
// Estas dependencias permiten probar la interfaz gráfica y el flujo de navegación
// de la app Cupcake, asegurando que todos los elementos de la UI y las pantallas
// funcionen correctamente desde el punto de vista del usuario.
// Se ejecutan en un emulador o dispositivo real.

// Importa la plataforma BOM (Bill of Materials) de Jetpack Compose.
// La BOM se encarga de mantener todas las versiones de las librerías de Compose
// sincronizadas entre sí, evitando conflictos de versiones.
// Aquí se usa la versión 2023.10.01 como referencia.
    androidTestImplementation(platform("androidx.compose:compose-bom:2023.10.01"))

// Permite realizar pruebas instrumentadas (en dispositivo o emulador)
// sobre interfaces creadas con Jetpack Compose.
// Usa la librería JUnit4 para definir y ejecutar las pruebas.
// Con esto puedes verificar que los botones, textos y demás elementos
// de la interfaz se comporten correctamente, e incluso simular clics o cambios de estado.
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")

// Proporciona herramientas para probar la navegación entre pantallas
// usando Jetpack Navigation Compose.
// Permite simular el NavController y comprobar que las rutas definidas
// (Start → Flavor → Pickup → Summary) funcionan correctamente.
    androidTestImplementation("androidx.navigation:navigation-testing:2.7.4")

// Librería de Espresso enfocada en probar los "intents" del sistema.
// En la app Cupcake, esto sirve para verificar que al presionar
// el botón "Send Order to Another App" se abra correctamente el intent
// de compartir la orden con otra aplicación (como correo, WhatsApp, etc.).
    androidTestImplementation("androidx.test.espresso:espresso-intents:3.5.1")

// Integra JUnit (framework de pruebas unitarias) con AndroidX Test.
// Permite escribir pruebas con anotaciones como @Test y ejecutarlas en Android.
// Trabaja en conjunto con Espresso y Compose Testing para realizar
// pruebas de UI de forma más completa.
    androidTestImplementation("androidx.test.ext:junit:1.1.5")

// En conjunto:
// Estas dependencias permiten probar la app Cupcake desde el punto de vista del usuario.
// Verifican que la navegación funcione, que los botones respondan correctamente,
// y que los Intents de Android (como el de compartir la orden) se ejecuten bien.
// Son fundamentales para garantizar la calidad y funcionamiento del flujo de pedido completo.



    debugImplementation("androidx.compose.ui:ui-test-manifest")
    debugImplementation("androidx.compose.ui:ui-tooling")
}


plugins {
    id("com.android.application")
    id("kotlin-android")
    id("kotlin-kapt")
    id("com.google.devtools.ksp")
    id("dagger.hilt.android.plugin")
}

android {
    namespace = "com.newsapp.tv"
    compileSdk = 34

    packaging {
        resources {
            excludes += "/META-INF/LICENSE-notice.md"
            // You might encounter other similar conflicts. Add them here as well.
            // For example:
            // excludes += "/META-INF/LICENSE.md"
            // excludes += "/META-INF/DEPENDENCIES"
            // excludes += "/META-INF/AL2.0"
            // excludes += "/META-INF/LGPL2.1"
        }
    }
    defaultConfig {
        applicationId = "com.newsapp.tv"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "com.newsapp.tv.HiltTestRunner"
        vectorDrawables {
            useSupportLibrary = true
        }

        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_17
            targetCompatibility = JavaVersion.VERSION_17
        }

        kotlinOptions {
            jvmTarget = "17"
        }

        // Add this block if not already present, or modify if it is
        kotlin {
            jvmToolchain(17)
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
        debug {
            enableUnitTestCoverage = true
        }
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "/META-INF/LICENSE.md"
        }
    }

    testOptions {
        unitTests {
            isIncludeAndroidResources = true
            isReturnDefaultValues = true
        }
    }
}

kotlin {
    jvmToolchain(17)
}

//
/*
tasks.withType<org.jetbrains.kotlin.gradle.internal.KaptGenerateStubsTask>().configureEach {
    kaptArgs.add("--add-opens=jdk.compiler/com.sun.tools.javac.main=ALL-UNNAMED")
    // You might need to add more --add-opens arguments if other packages are reported as inaccessible
    // For example:
    // kaptArgs.add("--add-opens=jdk.compiler/com.sun.tools.javac.api=ALL-UNNAMED")
    // kaptArgs.add("--add-opens=jdk.compiler/com.sun.tools.javac.util=ALL-UNNAMED")
}

// It's also good practice to apply this to the general Kapt task as well,
// though KaptGenerateStubsTask is usually where this specific error surfaces.
tasks.withType<org.jetbrains.kotlin.gradle.tasks.Kapt>().configureEach {
    kaptArgs.add("--add-opens=jdk.compiler/com.sun.tools.javac.main=ALL-UNNAMED")
    // Add other --add-opens if necessary, mirroring the KaptGenerateStubsTask
}
*/
kapt {
    arguments {
        // For Java 9+ you may need to add --add-opens options to workaround this error:
        // java.lang.IllegalAccessError: class com.sun.tools.javac.processing.JavacProcessingEnvironment
        // Make sure to use the correct module name based on your JDK version and the error message.
        arg("--add-opens=jdk.compiler/com.sun.tools.javac.main=ALL-UNNAMED")
        // You might need to add more --add-opens arguments if other packages are reported as inaccessible
        // For example:
        // arg("--add-opens=jdk.compiler/com.sun.tools.javac.api=ALL-UNNAMED")
        // arg("--add-opens=jdk.compiler/com.sun.tools.javac.util=ALL-UNNAMED")
    }
}

dependencies {
    // Core Android dependencies
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.activity:activity-compose:1.8.2")
    
    // Compose dependencies
    implementation(platform("androidx.compose:compose-bom:2023.08.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.tv:tv-foundation:1.0.0-alpha10")
    implementation("androidx.tv:tv-material:1.0.0-alpha10")
    
    // Room dependencies
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")
    
    // Networking
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    
    // RSS Parser
    implementation("com.rometools:rome:2.1.0")

    // Hilt
    implementation("com.google.dagger:hilt-android:2.48")
    kapt("com.google.dagger:hilt-android-compiler:2.48")
    
    // Testing dependencies
    testImplementation("junit:junit:4.13.2")
    testImplementation("io.mockk:mockk:1.13.8")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.3")
    testImplementation("androidx.arch.core:core-testing:2.2.0")
    testImplementation("com.google.truth:truth:1.1.5")
    testImplementation("androidx.room:room-testing:2.6.1")
    testImplementation("app.cash.turbine:turbine:1.0.0") // For Flow testing
    
    // Android Testing
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2023.08.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    androidTestImplementation("androidx.test:runner:1.5.2")
    androidTestImplementation("androidx.test:rules:1.5.0")
    androidTestImplementation("com.google.dagger:hilt-android-testing:2.48")
    androidTestImplementation("io.mockk:mockk-android:1.13.8")
    androidTestImplementation("androidx.tv:tv-foundation:1.0.0-alpha10")
    kaptAndroidTest("com.google.dagger:hilt-android-compiler:2.48")
    
    // Debug implementations
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android") version "1.9.10" apply false
}

configurations.all {
    resolutionStrategy.force(
        "org.jetbrains.kotlin:kotlin-stdlib:1.9.10",
        "org.jetbrains.kotlin:kotlin-stdlib-jdk7:1.9.10",
        "org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.9.10"
    )
}

android {
    namespace = "com.example.agorausers"
    compileSdk = 33

    defaultConfig {
        applicationId = "com.example.agorausers"
        minSdk = 24
        targetSdk = 33
        versionCode = 1
        versionName = "1.0"

        packagingOptions {
            resources {
                excludes += setOf(
                    "META-INF/DEPENDENCIES",
                    "META-INF/LICENSE",
                    "META-INF/LICENSE.txt",
                    "META-INF/NOTICE",
                    "META-INF/NOTICE.txt"
                )
            }
        }
    }

    buildTypes {
        getByName("release") {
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
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.9.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.lifecycle:lifecycle-viewmodel:2.6.1")
    implementation("androidx.lifecycle:lifecycle-livedata:2.6.1")
    implementation("androidx.room:room-runtime:2.5.2")
    annotationProcessor("androidx.room:room-compiler:2.5.2")
    implementation("androidx.room:room-ktx:2.5.2")
    implementation("androidx.recyclerview:recyclerview:1.3.0")
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.9.10")
    testImplementation("junit:junit:4.13.2")

// pruebas instrumentadas Android (si las necesitas)
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

}

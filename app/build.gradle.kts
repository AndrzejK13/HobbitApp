plugins {
    id("buildsrc.convention.kotlin-jvm")

    // Apply the Application plugin to add supgradlew shadowJarport for building an executable JVM application.
    application
    id("com.github.johnrengelman.shadow") version "8.1.1"
}

dependencies {
    implementation(libs.kotlinxCoroutines)

    testImplementation(kotlin("test-junit"))
    testImplementation(libs.junit4)
    testImplementation(libs.kotlinxCoroutinesTest)
    testImplementation(libs.mockk)
}

application {
    // Define the Fully Qualified Name for the application main class
    mainClass = "App.kt"
}

java.sourceSets["test"].java {
    srcDir("src/main/kotlin")
}

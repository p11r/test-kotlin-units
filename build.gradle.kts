plugins {
    kotlin("jvm") version "2.2.21"
}

group = "de.binaerraum"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation("eu.sirotin.kotunil:kotunil-jvm:4.2.3")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}
// Demo Paper plugin. Consumes the public API only and serves as a reference on how
// to build complete menus with the library.

plugins {
    java
    id("com.gradleup.shadow") version "8.3.5"
}

repositories {
    maven("https://repo.papermc.io/repository/maven-public/")
    mavenLocal()
}

dependencies {
    implementation(project(":glyphic-paper"))

    compileOnly("io.papermc.paper:paper-api:1.21.7-R0.1-SNAPSHOT")
}

tasks.shadowJar {
    archiveClassifier.set("")
    // Adventure (and MiniMessage) are provided by Paper at runtime.
    dependencies {
        exclude(dependency("net.kyori:.*:.*"))
    }
}

tasks.build {
    dependsOn(tasks.shadowJar)
}
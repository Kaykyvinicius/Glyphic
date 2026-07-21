// Platform integration layer. Owns all coupling to Paper, Nexo and Triumph GUI.

plugins {
    `java-library`
    `maven-publish`
}

repositories {
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://libraries.minecraft.net/")
    maven("https://repo.nexomc.com/releases")
}

java {
    withSourcesJar()
    withJavadocJar()
}

tasks.withType<Javadoc>().configureEach {
    (options as StandardJavadocDocletOptions).addStringOption("Xdoclint:none", "-quiet")
}

dependencies {
    api(project(":glyphic-api"))

    // Triumph GUI is a library shaded into the consumer plugin, not a server plugin.
    api("dev.triumphteam:triumph-gui-paper:3.1.13")

    // Provided by the server at runtime.
    compileOnly("io.papermc.paper:paper-api:1.21.7-R0.1-SNAPSHOT")
    compileOnly("com.nexomc:nexo:1.21.0")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            pom {
                name.set("Glyphic Paper")
                description.set("Paper implementation of the Glyphic menu library (Nexo + Triumph GUI).")
                url.set("https://github.com/kaykyvinicius/Glyphic")
                licenses {
                    license {
                        name.set("MIT License")
                        url.set("https://opensource.org/licenses/MIT")
                    }
                }
                developers {
                    developer {
                        id.set("kaykyvinicius")
                        name.set("Kayky Vinicius")
                    }
                }
            }
        }
    }
}
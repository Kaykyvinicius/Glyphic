// Platform integration layer. Owns all coupling to Paper, Nexo and Triumph GUI.

import com.vanniktech.maven.publish.SonatypeHost

plugins {
    `java-library`
    id("com.vanniktech.maven.publish") version "0.30.0"
}

repositories {
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://libraries.minecraft.net/")
    maven("https://repo.nexomc.com/releases")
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

mavenPublishing {
    publishToMavenCentral(SonatypeHost.CENTRAL_PORTAL)
    if (!version.toString().endsWith("SNAPSHOT")) {
        signAllPublications()
    }
    coordinates("io.github.kaykyvinicius", "glyphic-paper", project.version.toString())

    pom {
        name.set("Glyphic Paper")
        description.set("Paper implementation of the Glyphic menu library (Nexo + Triumph GUI).")
        url.set("https://github.com/Kaykyvinicius/Glyphic")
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
        scm {
            url.set("https://github.com/Kaykyvinicius/Glyphic")
            connection.set("scm:git:git://github.com/Kaykyvinicius/Glyphic.git")
            developerConnection.set("scm:git:ssh://github.com/Kaykyvinicius/Glyphic.git")
        }
    }
}

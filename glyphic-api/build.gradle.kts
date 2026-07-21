// Pure core. Must never depend on Bukkit, Paper, Nexo or Triumph GUI.
// Only Adventure (platform-neutral text) is allowed here.

import com.vanniktech.maven.publish.SonatypeHost

plugins {
    `java-library`
    id("com.vanniktech.maven.publish") version "0.30.0"
}

tasks.withType<Javadoc>().configureEach {
    (options as StandardJavadocDocletOptions).addStringOption("Xdoclint:none", "-quiet")
}

dependencies {
    api("net.kyori:adventure-api:4.22.0")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

mavenPublishing {
    publishToMavenCentral(SonatypeHost.CENTRAL_PORTAL)
    if (!version.toString().endsWith("SNAPSHOT")) {
        signAllPublications()
    }
    coordinates("io.github.kaykyvinicius", "glyphic-api", project.version.toString())

    pom {
        name.set("Glyphic API")
        description.set("Contracts and pure model of the Glyphic menu library.")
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

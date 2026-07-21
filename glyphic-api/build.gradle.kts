// Pure core. Must never depend on Bukkit, Paper, Nexo or Triumph GUI.
// Only Adventure (platform-neutral text) is allowed here.

plugins {
    `java-library`
    `maven-publish`
}

java {
    withSourcesJar()
    withJavadocJar()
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

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            pom {
                name.set("Glyphic API")
                description.set("Contracts and pure model of the Glyphic menu library.")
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
plugins {
    id("java-library")
    id("maven-publish")
    id("com.gradleup.shadow") version "9.5.1"
}

version = "4.0.0"
var githubName: String? = System.getenv("GITHUB_USERNAME")
var githubToken: String? = System.getenv("GITHUB_TOKEN")

repositories {
    mavenCentral()
    maven {
        name = "Java-Libraries"
        url = uri("https://maven.pkg.github.com/$githubName/Java-Libraries")
        credentials {
            username = githubName
            password = githubToken
        }
    }
}

dependencies {
    implementation("com.github.try:utilities:1.1.3")
    implementation("com.github.try.jsf:colors:1.0.5")
    implementation("org.jetbrains:annotations:26.1.0")

    testImplementation(platform("org.junit:junit-bom:5.11.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks {
    shadowJar {
        archiveBaseName = "SLI"
        archiveVersion = project.version.toString()
        archiveClassifier = ""
    }

    jar {
        enabled = false
    }
    test {
        useJUnitPlatform()
        failOnNoDiscoveredTests = false
    }
}

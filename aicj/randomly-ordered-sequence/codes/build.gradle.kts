plugins {
    id("java")
    id("application")
}

group = "io.github.risu729"
version = "0.1.0"

repositories {
    mavenCentral()
}

dependencies {
}

application {
    mainClass.set("io.github.risu729.mathee.Main")
}
val mapstructVersion: String = "1.5.5.Final"
val jpaModelGenVersion: String = "6.5.2.Final"

plugins {
    id("java")
    id("org.springframework.boot") version("3.5.10")
    id("io.spring.dependency-management") version("1.1.7")
    id("maven-publish")
}

group = "ru.kirill"
version = providers.gradleProperty("appVersion")
    .getOrElse("1.0.0-SNAPSHOT")

publishing {
    publications {
        create<MavenPublication>("bootJar") {
            artifact(tasks.named("bootJar"))
            artifactId = "personal-app"
        }
    }

    repositories {
        maven {
            name = "nexus"
            url = uri("http://153.51.181.94:8081/repository/maven-snapshots/")
            isAllowInsecureProtocol = true
            credentials {
                username = "kirill"
                password = "12345678"
            }
        }
    }
}

repositories {

    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.projectlombok:lombok")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    runtimeOnly("org.postgresql:postgresql")
    implementation("org.flywaydb:flyway-core")
    implementation("org.flywaydb:flyway-database-postgresql")
    implementation("org.mapstruct:mapstruct:${mapstructVersion}")
    annotationProcessor("org.projectlombok:lombok")
    annotationProcessor("org.mapstruct:mapstruct-processor:${mapstructVersion}")
    annotationProcessor("org.projectlombok:lombok-mapstruct-binding:0.2.0")
    annotationProcessor("org.hibernate:hibernate-jpamodelgen:${jpaModelGenVersion}")
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.boot:spring-boot-starter-webflux")
    testImplementation("org.springframework.boot:spring-boot-testcontainers")
    testImplementation("org.testcontainers:junit-jupiter")
    testImplementation("org.testcontainers:postgresql")
}

tasks.test {
    useJUnitPlatform()
}
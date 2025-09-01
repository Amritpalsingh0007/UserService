plugins {
	java
	id("org.springframework.boot") version "4.0.0-M1"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.akal"
version = "0.0.1-SNAPSHOT"
description = "User Service for consuming user info from kafka"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(24)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter")
	implementation ("org.springframework.boot:spring-boot-starter-web")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	//Jpa
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")
	//mysql
	implementation("com.mysql:mysql-connector-j:9.4.0")

	//lombok
	compileOnly("org.projectlombok:lombok:1.18.38")
	annotationProcessor("org.projectlombok:lombok:1.18.38")
	testAnnotationProcessor("org.projectlombok:lombok:1.18.38")
	testImplementation("org.projectlombok:lombok:1.18.38")

	//jackson-databind
	implementation("com.fasterxml.jackson.core:jackson-databind:2.20.0-rc1")

	// kafka
	implementation ("org.springframework.boot:spring-boot-starter")
	implementation ("org.springframework.boot:spring-boot-starter-kafka")
	implementation("org.springframework.kafka:spring-kafka:4.0.0-M4")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
	useJUnitPlatform()
}

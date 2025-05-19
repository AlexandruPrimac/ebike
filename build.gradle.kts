plugins {
	java
	id("org.springframework.boot") version "3.4.2"
	id("io.spring.dependency-management") version "1.1.7"
	id("application")
}

group = "be.kdg"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

configurations {
	compileOnly {
		extendsFrom(configurations.annotationProcessor.get())
	}
}

repositories {
	mavenCentral()
}

dependencies {
	/* ───── Spring Boot starters ───── */
	implementation("org.springframework.boot:spring-boot-starter")
	implementation("org.springframework.boot:spring-boot-starter-web")
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")
	implementation("org.springframework.boot:spring-boot-starter-thymeleaf")
	implementation("org.springframework.boot:spring-boot-starter-validation")
	implementation("org.springframework.boot:spring-boot-starter-security")
	implementation("org.springframework.boot:spring-boot-starter-actuator")
	implementation("org.springframework.boot:spring-boot-starter-jdbc")
	implementation("org.springframework.boot:spring-boot-starter-logging")

	/* ───── Thymeleaf extras ───── */
	implementation("org.thymeleaf.extras:thymeleaf-extras-springsecurity6")

	/* ───── Database ───── */
	runtimeOnly("org.postgresql:postgresql")
	implementation("org.postgresql:postgresql:42.7.5")

	/* ───── Lombok ───── */
	compileOnly("org.projectlombok:lombok")
	annotationProcessor("org.projectlombok:lombok")

	/* ───── ModelMapper / MapStruct ───── */
	implementation("org.modelmapper:modelmapper:3.2.0")
	implementation("org.mapstruct:mapstruct:1.6.3")
	annotationProcessor("org.mapstruct:mapstruct-processor:1.6.3")

	/* ───── WebJars (Bootstrap + locator) ───── */
	implementation("org.webjars:bootstrap:5.3.2")
	implementation("org.webjars:webjars-locator-core:0.48")

	/* ───── WebClient ───── */
	implementation("org.springframework.boot:spring-boot-starter-webflux")

	/* ───── JSON & CSV utilities ───── */
	implementation("com.google.code.gson:gson:2.10.1")
	implementation("com.opencsv:opencsv:5.8")

	/* ───── ZXing (QR codes) ───── */
	implementation("com.google.zxing:core:3.5.2")
	implementation("com.google.zxing:javase:3.5.2")

	/* ───── Development tools ───── */
	developmentOnly("org.springframework.boot:spring-boot-devtools")
	developmentOnly("org.springframework.boot:spring-boot-docker-compose")

	/* ───── Testing ───── */
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.mockito:mockito-core:5.2.0")
	testImplementation("org.junit.jupiter:junit-jupiter:5.9.3")
	testImplementation(platform("org.junit:junit-bom:5.10.0"))
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")

	/* ───── Chart-JS + plugins ───── */
	implementation("org.webjars.npm:chart.js:4.4.0")
	implementation("org.webjars.npm:chartjs-plugin-zoom:2.0.1")
	implementation("org.webjars.npm:luxon:3.4.0")
}

tasks.withType<Test> {
	useJUnitPlatform()
}

application {
	mainClass.set("be.kdg.springprojectebike.Application")
}



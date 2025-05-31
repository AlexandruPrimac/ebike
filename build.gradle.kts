plugins {
	java
	id("org.springframework.boot") version "3.4.2"
	id("io.spring.dependency-management") version "1.1.7"
	id("application") // Apply the application plugin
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
	/* ───── Spring Boot Starters ───── */
	implementation("org.springframework.boot:spring-boot-starter")
	implementation("org.springframework.boot:spring-boot-starter-web")
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")
	implementation("org.springframework.boot:spring-boot-starter-thymeleaf")
	implementation("org.springframework.boot:spring-boot-starter-validation")
	implementation("org.springframework.boot:spring-boot-starter-security")
	implementation("org.springframework.boot:spring-boot-starter-actuator")
	implementation("org.springframework.boot:spring-boot-starter-jdbc")
	implementation("org.springframework.boot:spring-boot-starter-logging")

	/* ───── Thymeleaf Extras ───── */
	implementation("org.thymeleaf.extras:thymeleaf-extras-springsecurity6")

	/* ───── Database ───── */
	runtimeOnly("org.postgresql:postgresql")
	implementation("org.postgresql:postgresql:42.7.5")

	/* ───── Lombok ───── */
	compileOnly("org.projectlombok:lombok")
	annotationProcessor("org.projectlombok:lombok")

	/* ───── Model Mapper ───── */
	implementation("org.modelmapper:modelmapper:3.2.0")

	/* ───── MapStruct ───── */
	implementation("org.mapstruct:mapstruct:1.6.3")
	annotationProcessor("org.mapstruct:mapstruct-processor:1.6.3")

	/* ───── Webjars ───── */
	implementation("org.webjars:bootstrap:5.3.2")
	implementation("org.webjars:webjars-locator-core:0.48")

	/* ───── Webclient ───── */
	implementation("org.springframework.boot:spring-boot-starter-webflux")

	/* ───── JSON ───── */
	implementation("com.google.code.gson:gson:2.10.1")

	/* ───── OpenCSV ───── */
	implementation("com.opencsv:opencsv:5.8")

	/* ───── ZXing for QR Code generation ───── */
	implementation("com.google.zxing:core:3.5.2")
	implementation("com.google.zxing:javase:3.5.2")

	/* ───── PDF ───── */
	implementation("org.xhtmlrenderer:flying-saucer-pdf-openpdf:9.1.22")
	implementation("com.github.librepdf:openpdf:1.3.30")

	/* ───── Email System ───── */
	implementation("org.springframework.boot:spring-boot-starter-mail")

	/* ───── Development Tools ───── */
	developmentOnly("org.springframework.boot:spring-boot-devtools")
	developmentOnly("org.springframework.boot:spring-boot-docker-compose")

	/* ───── Chart-JS + plugins ───── */
	implementation("org.webjars.npm:chart.js:4.4.0")
	implementation("org.webjars.npm:chartjs-plugin-zoom:2.0.1")
	implementation("org.webjars.npm:luxon:3.4.0")

	/* ───── Testing ───── */
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.mockito:mockito-core:5.2.0")
	testImplementation("org.junit.jupiter:junit-jupiter:5.9.3")
	testImplementation(platform("org.junit:junit-bom:5.10.0"))
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
	useJUnitPlatform()
}

application {
	// Specify the main class of your application
	mainClass.set("be.kdg.springprojectebike.Application")
}

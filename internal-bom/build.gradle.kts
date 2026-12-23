plugins {
    id("java-platform")
    id("java-experiments.bom-publish")
}

description = "Example of BOM for internal usage"

javaPlatform {
    allowDependencies()
}

dependencies {
    api(platform("org.junit:junit-bom:6.1.3"))
    api(platform("org.testcontainers:testcontainers-bom:2.0.5"))
    api(platform("io.github.mfvanek:pg-index-health-bom:0.60.0"))
    api(platform("org.mockito:mockito-bom:5.25.0"))
    api(platform("org.assertj:assertj-bom:3.27.7"))

    constraints {
        api("com.google.code.findbugs:jsr305:3.0.2")
        api("org.postgresql:postgresql:42.7.15")
        api("com.zaxxer:HikariCP:7.1.0")
        api("ch.qos.logback:logback-classic:1.6.10")
        api("org.slf4j:slf4j-api:2.0.20")
        api("com.h2database:h2:2.5.252")
        api("jakarta.annotation:jakarta.annotation-api:3.0.0")
        api("org.threeten:threeten-extra:1.11.0")
        api("io.netty:netty-all:4.2.21.Final")
    }
}

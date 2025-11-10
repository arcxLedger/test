plugins {
    id("io.github.arcxLedger.gradle.module.library")
    id("io.github.arcxLedger.gradle.feature.protobuf")
}


dependencies{
    implementation("org.junit.jupiter:junit-jupiter-api:5.10.3") { because("org.junit.jupiter.api") }
    implementation("org.junit.jupiter:junit-jupiter-engine:5.10.3") { because("org.junit.jupiter.engine") }
    implementation("io.grpc:protoc-gen-grpc-java:1.72.0")
    implementation("com.google.protobuf:protoc:4.31.1")
    implementation("io.grpc:grpc-stub:1.72.0")
    implementation("com.google.protobuf:protobuf-java:4.31.1")
    implementation("com.google.protobuf:protobuf-java-util:4.31.1")
    implementation("com.google.guava:guava:33.4.8-jre") { because("com.google.common") }
    implementation("io.grpc:grpc-protobuf:1.72.0")
}

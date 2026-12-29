plugins {
    java
    id("net.me1312.bridge")
}

group = "net.ME1312"
version = "-PLACEHOLDER"

repositories {
    mavenCentral()
    maven("https://libraries.minecraft.net/") {
        content { includeGroup("com.mojang") }
    }
}

dependencies {
    implementation("com.alibaba.fastjson2:fastjson2:2.0.51")
    implementation("org.ow2.asm:asm:9.11.1")
    implementation("net.ME1312.ASM:bridge-asm:-PLACEHOLDER")
    compileOnly("com.mojang:authlib:1.5.16")
    compileOnly("io.netty:netty-all:4.0.10.Final")
    compileOnly(project(":bridge"))
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

sourceSets.main {
    java.setSrcDirs(listOf("java"))
    resources.setSrcDirs(listOf("resources"))
    resources.exclude("META-INF/MANIFEST.MF")
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(8)
    options.compilerArgs.add("-parameters")
}

val runtimeLibraries = configurations.runtimeClasspath
val githubRunNumber = providers.environmentVariable("GITHUB_RUN_NUMBER")
val fatJar by tasks.registering(Jar::class) {
    description = "Assembles the executable VanillaCord JAR with its runtime dependencies."
    group = "build"
    archiveFileName.set("VanillaCord.jar")
    destinationDirectory.set(layout.projectDirectory.dir("artifacts"))
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    manifest.from("resources/META-INF/MANIFEST.MF")
    githubRunNumber.orNull?.let { manifest.attributes("Implementation-Version" to it) }

    from(sourceSets.main.map { it.output })
    from("LICENSE")
    dependsOn(runtimeLibraries)
    from({ runtimeLibraries.get().map { if (it.isDirectory) it else zipTree(it) } }) {
        exclude("META-INF/MANIFEST.MF", "META-INF/*.SF", "META-INF/*.RSA", "META-INF/*.DSA")
    }
}

tasks.jar {
    from("LICENSE")
}

tasks.assemble {
    dependsOn(fatJar)
}

tasks.clean {
    delete(fatJar.flatMap { it.archiveFile })
}

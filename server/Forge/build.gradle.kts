plugins {
    java
    kotlin("jvm")
    id("net.minecraftforge.gradle") version "[6.0,6.2)"
}

repositories {
    maven("https://maven.minecraftforge.net/")
    maven("https://repo.spongepowered.org/repository/maven-public/")
    maven("https://maven.aliyun.com/repository/public")
    mavenCentral()
}

val minecraftVersion = "1.20.1"
val forgeVersion = "47.4.29"

minecraft {
    mappings("official", minecraftVersion)
}

// 只把 AdapterCommon（连带 common-Bot）及其第三方依赖打进来；
// Forge / Minecraft 本体由服务端提供，绝不进包。
val bundle: Configuration by configurations.creating

dependencies {
    minecraft("net.minecraftforge:forge:$minecraftVersion-$forgeVersion")
    implementation(project(":server-AdapterCommon"))
    implementation(kotlin("stdlib"))
    bundle(project(":server-AdapterCommon"))
}

// 手写 fat jar：把 bundle（AdapterCommon + common-Bot + 第三方依赖）解开塞进同一个 jar。
// 不用 shadow 插件——ForgeGradle 6 与它抢 task 名，容易踩坑。
val fatJar by tasks.registering(Jar::class) {
    archiveFileName.set("KajiuliBot-Forge-${project.version}.jar")
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from(sourceSets.main.get().output)
    from(bundle.map { if (it.isDirectory) it else zipTree(it) })
    exclude("net/minecraft/**", "net/minecraftforge/**", "cpw/mods/**")
    exclude("META-INF/*.SF", "META-INF/*.DSA", "META-INF/*.RSA", "module-info.class")
    manifest { attributes("FMLModType" to "MOD") }
}

tasks.build { dependsOn(fatJar) }

java { toolchain { languageVersion.set(JavaLanguageVersion.of(17)) } }
kotlin.jvmToolchain(17)

tasks.processResources {
    val v = rootProject.version.toString()
    inputs.property("version", v)
    filteringCharset = "UTF-8"
    filesMatching("META-INF/mods.toml") { expand("version" to v) }
}

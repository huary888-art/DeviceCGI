import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    kotlin("multiplatform")
    id("org.jetbrains.compose")
}

group = "com.huary"
version = "1.0.4"

repositories {
    // 添加国内镜像源加速依赖下载
    maven { url = uri("https://maven.aliyun.com/repository/google") }
    maven { url = uri("https://maven.aliyun.com/repository/central") }
    maven { url = uri("https://maven.aliyun.com/repository/gradle-plugin") }
    maven { url = uri("https://maven.aliyun.com/repository/kotlin") }
    
    // 添加其他可靠的镜像源
    maven { url = uri("https://mirrors.cloud.tencent.com/nexus/repository/maven-public/") }
    maven { url = uri("https://repo1.maven.org/maven2/") }
    
    // 保留原始仓库作为后备
    google()
    mavenCentral()
    maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
}

val coroutinesVersion = "1.6.4"
val ktorVersion = "2.2.1"

kotlin {
    jvm {
        // 使用系统已安装的Java版本，不指定具体版本以避免下载
        withJava()
    }
    sourceSets {
        val jvmMain by getting {
            dependencies {
                implementation(compose.desktop.currentOs)
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:$coroutinesVersion")
                implementation("io.ktor:ktor-client-cio:$ktorVersion")
                implementation("io.ktor:ktor-client-core:$ktorVersion")
                implementation("io.ktor:ktor-client-content-negotiation:$ktorVersion")
                implementation("io.ktor:ktor-serialization-kotlinx-json:$ktorVersion")
                implementation("com.squareup.okio:okio:3.4.0")
                implementation("br.com.devsrsouza.compose.icons:feather:1.1.0")
                implementation("com.squareup.moshi:moshi-kotlin:1.13.0")
            }
        }
        val jvmTest by getting
    }
}

compose.desktop {
    application {
        mainClass = "MainKt"
        nativeDistributions {
            appResourcesRootDir.set(project.layout.projectDirectory.dir("resources"))
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "DeviceCGI"
            packageVersion = "1.0.4"
            windows() {
                iconFile.set(project.file("./launcher/icon.ico"))
            }
            macOS(){
                iconFile.set(project.file("./launcher/icon.ico"))
            }
        }
    }

}

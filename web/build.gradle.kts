plugins {
 kotlin("multiplatform") version "2.4.21"
 id("org.jetbrains.kotlin.plugin.compose") version "2.4.21"
 id("org.jetbrains.compose") version "1.10.3"
}
kotlin {
 @OptIn(org.jetbrains.kotlin.gradle.ExperimentalWasmDsl::class)
 wasmJs { browser(); binaries.executable() }
 sourceSets { wasmJsMain.dependencies {
  implementation(compose.runtime)
  implementation(compose.foundation)
  implementation(compose.material3)
  implementation(compose.ui)
  implementation("org.jetbrains.kotlinx:kotlinx-browser:0.3")
 } }
}

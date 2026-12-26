plugins { alias(libs.plugins.kotlin.jvm) }
kotlin { jvmToolchain(21) }
dependencies {
    implementation(libs.kotlinx.coroutines.core)
    implementation("com.google.code.gson:gson:2.10.1")
    // Patched copy (third_party/luaj): 1.0.3 lost global writes whose name is
    // constant #256+ in a chunk — big face scripts broke.
    implementation(files("libs/luaj-1.0.3-wf1.jar"))
    testImplementation(libs.junit)
}
tasks.test {
    systemProperty("watch.sample", providers.gradleProperty("watchSamplePath").orElse("").get())
}

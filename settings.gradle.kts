rootProject.name = "VanillaCord"

includeBuild("dependency/bridge/bridge-plugin")

listOf("bridge", "bridge-test").forEach { module ->
    include(":$module")
    project(":$module").projectDir = file("dependency/bridge/$module")
}

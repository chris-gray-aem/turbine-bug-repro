load("@rules_java//java:java_library.bzl", "java_library")
load("@rules_java//java:java_plugin.bzl", "java_plugin")

java_library(
    name = "p1",
    srcs = [
        "Settings.java",
    ],
    plugins = [":immutables_plugin"],
    visibility = ["//:__subpackages__"],
    deps = [
        "@tbrm//:org_immutables_value_annotations"
    ],
)

java_plugin(
    name = "immutables_plugin",
    processor_class = "org.immutables.processor.ProxyProcessor",
    deps = ["@tbrm//:org_immutables_value_processor"],
)

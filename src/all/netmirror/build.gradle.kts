import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

yuzono {
    name = "NetMirror"
    versionCode = 1104
    contentWarning = ContentWarning.SAFE
    libVersion = "16"

    // Preserve the source IDs of the legacy single-factory NetMirror extension.
    mapOf(
        "Netflix" to 5181466391484419888L,
        "Prime Video" to 5181466391484419889L,
        "Hotstar" to 5181466391484419890L,
        "Disney" to 5181466391484419891L,
        "Marvel" to 5181466391484419892L,
        "Star Wars" to 5181466391484419893L,
        "Pixar" to 5181466391484419894L,
    ).forEach { (sourceName, sourceId) ->
        source {
            name = sourceName
            lang = "all"
            id = sourceId
            baseUrl = "https://net89.cc/mobile"
        }
    }
}

dependencies {
    implementation(project(":lib:cloudflareinterceptor"))
    implementation(project(":lib:playlistutils"))
}

plugins {
    id("ext-android")
}

extension {
    name = "Local PDF"
    className = ".LocalPDF"
    versionCode = 5

    source {
        lang = "other"
    }
}

dependencies {
    compileOnly("com.github.tachiyomiorg:unifile:e0def6b3dc")
}

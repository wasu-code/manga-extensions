plugins {
    id("ext-android")
}

extension {
    name = "AnyWeb"
    className = ".AnyWeb"
    versionCode = 5

    source {
        name = "AnyWebpage Scraper"
        lang = "other"
    }
}

dependencies {
    compileOnly(libs.preference.ktx)
}

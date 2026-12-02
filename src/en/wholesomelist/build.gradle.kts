import buildlogic.ContentWarning

plugins {
    id("ext-android")
}

extension {
    name = "Wholesome Hentai God List"
    className = ".WholesomeList"
    versionCode = 3
    contentWarning = ContentWarning.NSFW

    source {
        lang = "en"
        baseUrl = "https://wholesomelist.com"
    }
}

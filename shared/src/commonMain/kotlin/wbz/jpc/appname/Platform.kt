package wbz.jpc.appname

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

package ru.nb.shine

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
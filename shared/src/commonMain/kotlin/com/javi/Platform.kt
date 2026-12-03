package com.javi

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

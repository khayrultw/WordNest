package com.kht.testapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
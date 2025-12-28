package com.example.gkapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
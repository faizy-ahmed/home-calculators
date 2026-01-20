package com.example.homecalculator

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
package com.sadadpsp.myporject

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
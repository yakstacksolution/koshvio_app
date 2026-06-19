package com.np.koshvio

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
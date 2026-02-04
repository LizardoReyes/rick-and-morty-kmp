package org.lizardoreyes.rickandmorty

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
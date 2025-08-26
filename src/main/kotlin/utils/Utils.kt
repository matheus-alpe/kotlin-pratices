package utils

import kotlin.random.Random

fun getRandomInt(maxValue: Int = 100): Int {
    return Random.nextInt(maxValue).also {
        println("generated the value: $it")
    }
}

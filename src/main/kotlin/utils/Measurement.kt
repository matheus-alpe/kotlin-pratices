package utils

import kotlin.time.measureTime

inline fun use(cb: () -> Unit) {
    val timeElapsed = measureTime {
        cb()
    }
    println("# time elapsed: $timeElapsed")
}

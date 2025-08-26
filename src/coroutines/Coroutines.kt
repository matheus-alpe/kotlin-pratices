package coroutines

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.random.Random

object Coroutines {
    fun example() = runBlocking {
        launch { doSomething() }
        doSomethingElse()
        println(">\trunBlocking")
    }

    private suspend fun doSomething() {
        delay(Random.nextLong(1, 5))
        println("-\tsuspending function")
    }

    private suspend fun doSomethingElse() = coroutineScope {
        delay(Random.nextLong(1, 5))
        println("-\tsuspending coroutineScope function")
    }
}
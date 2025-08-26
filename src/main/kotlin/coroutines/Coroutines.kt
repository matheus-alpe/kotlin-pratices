package coroutines

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.random.Random

object Coroutines {
    fun example() = runBlocking {
        println(">>>>\trunBlocking [start]")
        doWorld()
        println("> next: 1")
        launch { doSomething() }
        println("> next: 2")
        doSomethingElse()
        println("> next: 3")
        explicitJob()
        println("> next: 3")
        spawnMultiples()
        println(">>>\trunBlocking [end]")
    }

    private suspend fun doSomething() {
        delay(Random.nextLong(2000, 5000))
        println("-\tsuspending function")
    }

    private suspend fun doSomethingElse() = coroutineScope {
        val delay = Random.nextLong(1000, 5000)
        delay(delay)
        println("-\tsuspending coroutineScope function delay by $delay ms")
    }

    private suspend fun doWorld() = coroutineScope { // this: CoroutineScope
        launch {
            delay(2000L)
            println("World 2")
        }
        launch {
            delay(1000L)
            println("World 1")
        }
        println("Hello")
    }

    private fun explicitJob() = runBlocking {
        val job = launch { // launch a new coroutine and keep a reference to its Job
            delay(1000L)
            println("explicitJob executed!")
        }
        println("explicitJob: before join")
        job.join() // wait until child coroutine completes
        println("explicitJob: after join")
    }

    private fun spawnMultiples() = runBlocking {
        repeat(50) { // launch a lot of coroutines
            launch {
                delay(5000L)
                print(".")
            }
        }
        println("spawnMultiples: launched 50 coroutines")
    }
}
package model

import utils.getRandomInt

object Model {
    fun example() {
        repeat(3) { create(it) }
    }

    private fun create(id: Int) {
        val p = Manager("Matt").apply {
            age = getRandomInt()
            city = "London"
        }

        println(p)
    }
}
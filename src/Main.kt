import coroutines.Coroutines
import model.Model
import utils.use

fun main(args: Array<String>) {
    use {
        Model.example()
        Coroutines.example()
    }

    println("done")
}
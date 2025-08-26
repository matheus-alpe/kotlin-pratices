import coroutines.Coroutines
import model.Model
import utils.use

fun main() {
    use {
        Model.example()
        Coroutines.example()
    }

    println("=== end ===")
}
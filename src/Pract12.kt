import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.*

suspend fun main() {
    try {
        val cslass = Class()
        val k = cslass.inp()

        GlobalScope.launch {
            for (i in 1..k) {
                println("$i раз")
                cslass.act()
            }
        }

        runBlocking {
            delay(30000L)
        }

    } catch (e: Exception) {
        println("Введите данные корректно")
    }
}
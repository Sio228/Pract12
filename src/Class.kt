import kotlinx.coroutines.*
class Class {

    fun inp (): Int {
        println("Введите количество операций:")
        val k = readLine()!!.toInt()

        if (k > 0) return k
        else {
            println("Количество действий должно быть больше 0")
            return 1
        }
    }

    fun act() {
        try {
            println("Введите первое число:")
            val a = readLine()!!.toDouble()

            println("Введите второе число:")
            val b = readLine()!!.toDouble()

            println("Выберите операцию:")
            println("1 - Деление, 2 - Возвидение 1 в 2, 3 - Умножениеы")

            val op = readLine()!!.toInt()

            when (op) {
                1 -> {
                    val res = a + b
                    println("Результат: $res")
                }
                2 -> {
                    val res = a - b
                    println("Результат: $res")
                }
                3 -> {
                    val res = a * b
                    println("Результат: $res")
                }
                else -> println("Неверный выбор операции")
            }

        } catch (e: Exception) {
            println("Ошибка ввода данных")
        }
    }
}

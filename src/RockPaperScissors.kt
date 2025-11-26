import kotlin.random.Random

fun main() {
    val options = arrayOf("Камень", "Бумага", "Ножницы")
    val gameChoice = options[Random.nextInt(options.size)]
    val userChoice = getUserChoice(options)
    printResult(userChoice, gameChoice)
}

fun getUserChoice(options: Array<String>): String {
    while (true) {
        print("Введите Камень, Бумага или Ножницы: ")
        val input = readLine()
        if (input in options) return input!!
        println("Неверный ввод.")
    }
}

fun printResult(user: String, computer: String) {
    val result = when {
        user == computer -> "Ничья!"
        user == "Камень" && computer == "Ножницы" -> "Вы победили!"
        user == "Бумага" && computer == "Камень" -> "Вы победили!"
        user == "Ножницы" && computer == "Бумага" -> "Вы победили!"
        else -> "Вы проиграли!"
    }
    println("Ваш выбор - $user. \nКомпьютер выбрал - $computer. \n$result")
}
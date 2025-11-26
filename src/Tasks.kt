fun showGameLogo() {
    println("EPIC QUEST")
}

fun showEnemy(name: String, level: Int) {
    println("Враг: $name (Уровень: $level)")
}

fun spawnEnemy(name: String, health: Int = 100, isBoss: Boolean = false) {
    println("Враг: $name (Здоровье: $health HP${if (isBoss) " | БОСС!" else ""})")
}

fun calculateXP(level: Int): Int {
    return level * 1000
}

fun checkInventory(item: String): Boolean {
    val inventory = listOf("Меч", "Щит", "Лук")
    return item in inventory
}

fun castSpell() {
    println("Каст случайного заклинания!")
}

fun castSpell(spell: String) {
    println("Каст заклинания $spell!")
}

fun castSpell(spell: String, power: Int) {
    println("Каст $spell с силой $power!")
}

fun createWeapon(name: String): String {
    return "Оружие: $name"
}

fun createWeapon(name: String, damage: Int): String {
    return "Оружие: $name (Урон: $damage)"
}

fun createWeapon(damage: Int, isMagic: Boolean): String {
    return "${if (isMagic) "Магическое" else "Обычное"} оружие (Урон: $damage)"
}

fun heal() {
    println("Лечение: +10 HP")
}

fun heal(amount: Int) {
    println("Лечение: +$amount HP")
}

fun heal(amount: Int, isPotion: Boolean) {
    if (isPotion) {
        println("Выпито зелье (+$amount HP)")
    } else {
        println("Заклинание лечения (+$amount HP)")
    }
}

fun main() {
    showGameLogo()
    showGameLogo()

    showEnemy("Гоблин", 2)
    showEnemy("Орк", 5)

    spawnEnemy("Слайм")
    spawnEnemy("Дракон", isBoss = true)

    spawnEnemy("Рыцарь тьмы", 300)
    spawnEnemy("Король Тьмы", 500, true)

    val xp = calculateXP(5)
    println("Опыт для 5 уровня: $xp")

    println("Меч в инвентаре: ${checkInventory("Меч")}")
    println("Зелье в инвентаре: ${checkInventory("Зелье")}")

    castSpell()
    castSpell("Огненный шар")
    castSpell("Ледяная стрела", 25)

    println(createWeapon("Меч"))
    println(createWeapon("Лук", 15))
    println(createWeapon(20, true))

    heal()
    heal(50)
    heal(100, true)
    heal(75, false)
}
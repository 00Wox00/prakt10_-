fun main() {
    try {
        val service = QualityService()
        val baseList = mutableListOf<BaseComputer>()
        println("введите данные")
        for (i in 1..3) {
            println("\nБазовый компьютер #$i:")
            print("Процессор: ")
            val proc = readln()
            print("Тактовая частота (МГц): ")
            val freq = readln().toInt()
            print("Оперативная память (Мб): ")
            val ram = readln().toInt()
            baseList.add(BaseComputer(proc, freq, ram))
        }
        val extendedList = mutableListOf<ExtendedComputer>()
        println("введите данные")
        for (i in 1..3) {
            println("\nРасширенный компьютер #$i:")
            print("Процессор: ")
            val proc = readln()
            print("Тактовая частота (МГц): ")
            val freq = readln().toInt()
            print("Оперативная память (Мб): ")
            val ram = readln().toInt()
            print("Объем винчестера (Гб): ")
            val hdd = readln().toInt()
            extendedList.add(ExtendedComputer(proc, freq, ram, hdd))
        }
        println("\nбазовые пк")
        if (baseList.isEmpty()) {
            println("Нет данных")
        } else {
            baseList.forEachIndexed { i, comp ->
                println("\n#${i + 1}:")
                comp.displayInfo()
            }
        }
        println("\nрасширение")
        if (extendedList.isEmpty()) {
            println("Нет данных")
        } else {
            extendedList.forEachIndexed { i, comp ->
                println("\n#${i + 1}:")
                comp.displayInfo()
            }
        }
        println("QualityService")
        val allComputers: List<Quality> = baseList + extendedList
        if (allComputers.isNotEmpty()) {
            println("\n1. Все значения качества:")
            service.printAllQualities(allComputers)
            if (baseList.isNotEmpty() && extendedList.isNotEmpty()) {
                println("\n2. Сравнение первого базового и первого расширенного:")
                println(service.compare(baseList[0], extendedList[0]))
            }
            println("\n3. Лучший компьютер:")
            val best = service.findBest(allComputers)
            if (best != null) {
                when (best) {
                    is ExtendedComputer -> best.displayInfo()
                    is BaseComputer -> best.displayInfo()
                }
            }
            println("\n4. Среднее качество:")
            println("   Все компьютеры: ${"%.2f".format(service.averageQuality(allComputers))}")
            println("   Базовые: ${"%.2f".format(service.averageQuality(baseList))}")
            println("   Расширенные: ${"%.2f".format(service.averageQuality(extendedList))}")
            println("\n5. Топ-3 компьютера по качеству:")
            val topThree = service.getTopThree(allComputers)
            topThree.forEachIndexed { i, comp ->
                val type = if (comp is ExtendedComputer) "Расширенный" else "Базовый"
                println("   ${i + 1}. $type: ${"%.2f".format(comp.calculateQuality())}")
            }
        } else {
            println("Нет объектов для анализа")
        }
        println("Программа завершена")
    } catch (e: NumberFormatException) {
        println("Ошибка, введен неверный формат данных")
    }
}
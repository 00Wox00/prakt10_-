class QualityService {

    fun compare(obj1: Quality, obj2: Quality): String {
        val q1 = obj1.calculateQuality()
        val q2 = obj2.calculateQuality()
        return when {
            q1 > q2 -> "Первый объект лучше (${"%.2f".format(q1)} > ${"%.2f".format(q2)})"
            q1 < q2 -> "Второй объект лучше (${"%.2f".format(q1)} < ${"%.2f".format(q2)})"
            else -> "Объекты равны (${"%.2f".format(q1)})"
        }
    }
    fun findBest(objects: List<Quality>): Quality? {
        return objects.maxByOrNull { it.calculateQuality() }
    }
    fun averageQuality(objects: List<Quality>): Double {
        if (objects.isEmpty()) return 0.0
        return objects.map { it.calculateQuality() }.average()
    }
    fun printAllQualities(objects: List<Quality>) {
        println("--- Все значения качества ---")
        objects.forEachIndexed { i, obj ->
            val type = when(obj) {
                is ExtendedComputer -> "Расширенный"
                is BaseComputer -> "Базовый"
                else -> "Неизвестный"
            }
            println("${i + 1}. $type: ${"%.2f".format(obj.calculateQuality())}")
        }
    }
    fun getTopThree(objects: List<Quality>): List<Quality> {
        return objects.sortedByDescending { it.calculateQuality() }.take(3)
    }
}
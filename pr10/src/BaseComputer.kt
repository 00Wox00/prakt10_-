open class BaseComputer : Computer, Quality {
    constructor() : super()
    constructor(processorName: String, frequency: Int, ram: Int)
            : super(processorName, frequency, ram)

    override fun getQuality(): Double {
        return (0.1 * frequency) + ram
    }
    override fun calculateQuality(): Double {
        return getQuality()
    }
    override fun displayInfo() {
        println("--- Базовый компьютер ---")
        println("Процессор: $processorName")
        println("Тактовая частота: $frequency МГц")
        println("Оперативная память: $ram Мб")
        println("Качество (Q): ${"%.2f".format(getQuality())}")
    }
}
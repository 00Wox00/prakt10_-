open class ExtendedComputer : BaseComputer {
    private var hdd: Int = 0
    constructor() : super() {
        this.hdd = 0
    }
    constructor(processorName: String, frequency: Int, ram: Int, hdd: Int)
            : super(processorName, frequency, ram) {
        this.hdd = hdd
    }
    override fun getQuality(): Double {
        return super.getQuality() + 0.5 * hdd
    }
    override fun calculateQuality(): Double {
        return getQuality()
    }
    override fun displayInfo() {
        println("--- Расширенный компьютер ---")
        println("Процессор: $processorName")
        println("Тактовая частота: $frequency МГц")
        println("Оперативная память: $ram Мб")
        println("Объем винчестера: $hdd Гб")
        println("Качество (Qp): ${"%.2f".format(getQuality())}")
    }
}
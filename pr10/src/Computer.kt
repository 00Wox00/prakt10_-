    abstract class Computer {
    protected var processorName: String
    protected var frequency: Int
    protected var ram: Int
    constructor() {
        this.processorName = "Unknown"
        this.frequency = 0
        this.ram = 0
    }
    constructor(processorName: String, frequency: Int, ram: Int) {
        this.processorName = processorName
        this.frequency = frequency
        this.ram = ram
    }
    abstract fun getQuality(): Double
    abstract fun displayInfo()
}
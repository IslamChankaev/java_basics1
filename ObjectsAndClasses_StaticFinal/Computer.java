public class Computer {
    public CPU CPU;
    public RAM RAM;
    public informationAccumulator informationAccumulator;
    public Screen screen;
    public Keyboard keyboard;
    public final String vendor;
    public final String name;
    public int totalWeight;

    public Computer(String vendor, String name, CPU CPU, RAM RAM, Screen screen,
                    informationAccumulator informationAccumulator, Keyboard keyboard) {
        this.CPU = CPU;
        this.RAM = RAM;
        this.informationAccumulator = informationAccumulator;
        this.screen = screen;
        this.keyboard = keyboard;
        this.name = name;
        this.vendor = vendor;
        this.totalWeight = totalWeight();
    }

    public int totalWeight() {
        totalWeight = keyboard.getWeight() + CPU.getWeight() +
                RAM.getWeight() + screen.getWeight() +
                informationAccumulator.getWeight();
        return totalWeight;
    }

    public void setCPU(CPU CPU) {
        this.CPU = CPU;
    }

    public CPU getCPU() {
        return CPU;
    }

    public void setRAM(RAM ram) {
        this.RAM = ram;
    }

    public RAM getRAM() {
        return RAM;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public Screen getScreen() {
        return screen;
    }

    public void setInformationAccumulator(informationAccumulator informationAccumulator) {
        this.informationAccumulator = informationAccumulator;
    }

    public informationAccumulator getInformationAccumulator() {
        return informationAccumulator;
    }

    public void setKeyboard(Keyboard keyboard) {
        this.keyboard = keyboard;
    }

    public Keyboard getKeyboard() {
        return keyboard;
    }

    public void setTotalWeight(int totalWeight) {
        this.totalWeight = totalWeight;
    }

    public int getTotalWeight() {
        return totalWeight;
    }

    public String getName() {
        return name;
    }

    public String getVendor() {
        return vendor;
    }

    public String toString() {
        return "Производитель:" + vendor + "\n"
                + "Имя:" + name + "\n"
                + "Процессор:" + "\n"
                + "Тип процессора:" + CPUType.encuwnc + "\n"
                + "Частота кадров:" + CPU.getFrequency() + "\n"
                + "Количество ядер:" + CPU.getNumberOfCores() + "\n"
                + "Вес процессора:" + CPU.getWeight() + "\n"
                + "Оперативная память:" + "\n"
                + "Вес блока:" + RAM.getWeight() + "\n"
                + "ОбЪем памяти:" + RAM.getVolume() + "\n"
                + "Тип памяти:" + RAMType.dhcbccdc + "\n"
                + "Информационный накорпитель:" + "\n"
                + "Объем памяти:" + informationAccumulator.getMemoryCapacity() + "\n"
                + "Вес блока:" + informationAccumulator.getWeight() + "\n"
                + "Тип информационного накопителя:" + informationAccumulatorType.HDD + "\n"
                + "Экран:" + "\n"
                + "Диагональ:" + screen.getDiagonal() + "\n"
                + "Вес экрана:" + screen.getWeight() + "\n"
                + "Тип экрагна:" + ScreenType.IPS + "\n"
                + "Клавиатура:" + "\n"
                + "Вес клавиатуры:" + keyboard.getWeight() + "\n"
                + "Подсветка:" + keyboard.getPresenceOfBacklight() + "\n"
                + "Тип клавиатуры:" + KeyboardType.jbverv + "\n"
                + "Вес компьютера:" + totalWeight
                + "\n"
                + "\n";


    }
}
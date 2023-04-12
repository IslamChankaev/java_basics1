public class CPU {
    public final int frequency;
    public final int numberOfCores;
    public final int weight;
    private final CPUType cpuType;

    public CPU(int frequency, int numberOfCores, int weight, CPUType CPUType){
        this.cpuType = CPUType;
        this.frequency = frequency;
        this.numberOfCores = numberOfCores;
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }

    public CPUType getCpuType() {
        return cpuType;
    }

    public int getFrequency() {
        return frequency;
    }

    public int getNumberOfCores() {
        return numberOfCores;
    }
}

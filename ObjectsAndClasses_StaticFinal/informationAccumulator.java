public class informationAccumulator {
    public final int memoryCapacity;
    public final int weight;
    private final informationAccumulatorType informationAccumulatorType;

    public informationAccumulator(int memoryCapacity,int weight,informationAccumulatorType informationAccumulatorType){
        this.weight = weight;
        this.memoryCapacity = memoryCapacity;
        this.informationAccumulatorType = informationAccumulatorType;
    }

    public int getWeight() {
        return weight;
    }

    public informationAccumulatorType getInformationAccumulatorType() {
        return informationAccumulatorType;
    }

    public int getMemoryCapacity() {
        return memoryCapacity;
    }
}

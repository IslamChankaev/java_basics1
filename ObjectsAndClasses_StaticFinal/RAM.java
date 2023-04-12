public class RAM {
    public final int weight;
    public final int volume;
    private final RAMType ramType;

    public RAM(int weight, int volume,RAMType RAMType){
        this.volume =volume;
        this.weight = weight;
        this.ramType = RAMType;
    }

    public int getWeight() {
        return weight;
    }

    public RAMType getRamType() {
        return ramType;
    }

    public int getVolume() {
        return volume;
    }
}

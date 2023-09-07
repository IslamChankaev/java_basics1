public class StationDepth {
    public String name;
    public String depth;

    public StationDepth(String name,String depth) {
        this.name = name;
        this.depth = depth;
    }

    @Override
    public String toString() {
        return "StationDepth{" +
                "name='" + name + '\'' +
                ", depth='" + depth + '\'' +
                '}';
    }
}




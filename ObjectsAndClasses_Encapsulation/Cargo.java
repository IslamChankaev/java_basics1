public class Cargo {

    private final Dimensions dimensions;
    private final double weight ;
    private final String address;
    private final boolean property;
    private final String registrationNumber;
    private final boolean fragile;

    public Cargo (Dimensions dimensions, double weight,String address,boolean property,
                  String registrationNumber,boolean fragile ){
        this.dimensions = dimensions;
        this.weight= weight;
        this.address = address;
        this.property= property;
        this.registrationNumber = registrationNumber;
        this.fragile = fragile;
    }
    public Cargo setDimensions(Dimensions dimensions){
        return new Cargo (dimensions,weight,address, property,registrationNumber, fragile);
    }
    public Dimensions getDimensions() {
        return dimensions;
    }
    public Cargo setWeight(double weight){
        return new  Cargo(dimensions,weight,address, property,registrationNumber, fragile);
    }
    public double getWeight() {
        return weight;
    }
    public Cargo setAddress(String address){
        return new Cargo(dimensions,weight,address, property,registrationNumber, fragile);
    }
    public String getAddress() {
        return address;
    }
    public Cargo setProperty(boolean property){
        return new Cargo(dimensions,weight,address, property,registrationNumber, fragile);
    }
    public boolean getProperty() {
        return property;
    }
    public Cargo setRegistrationNumber(String registrationNumber){
        return new Cargo(dimensions,weight,address, property,registrationNumber, fragile);
    }
    public String getRegistrationNumber() {
        return registrationNumber;
    }
    public Cargo fragile(boolean fragile){
        return new Cargo(dimensions,weight,address, property,registrationNumber, fragile);
    }
    public boolean getFragile() {
        return fragile;
    }
}

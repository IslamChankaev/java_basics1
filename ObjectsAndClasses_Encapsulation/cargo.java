public class cargo {

    private final Dimensions dimensions;
    private final double weight ;
    private final String address;
    private final boolean property;
    private final String registrationNumber;
    private final boolean fragile;

    public cargo (Dimensions dimensions, double weight,String address,boolean property,
                  String registrationNumber,boolean fragile ){
        this.dimensions = dimensions;
        this.weight= weight;
        this.address = address;
        this.property= property;
        this.registrationNumber = registrationNumber;
        this.fragile = fragile;
    }
    public  cargo setDimensions(Dimensions dimensions){
        return new cargo(dimensions,weight,address, property,registrationNumber, fragile);
    }
    public Dimensions get Dimensions() {
        return dimensions;
    }
    public cargo setWeight(double weight){
        return new  cargo(dimensions,weight,address, property,registrationNumber, fragile);
    }
    public double getWeight() {
        return weight;
    }
    public cargo setAddress(String address){
        return new cargo(dimensions,weight,address, property,registrationNumber, fragile);
    }
    public String getAddress() {
        return address;
    }
    public cargo setProperty(boolean property){
        return new cargo(dimensions,weight,address, property,registrationNumber, fragile);
    }
    public boolean getProperty() {
        return property;
    }
    public cargo setRegistrationNumber(String registrationNumber){
        return new cargo(dimensions,weight,address, property,registrationNumber, fragile);
    }
    public String getRegistrationNumber() {
        return registrationNumber;
    }
    public cargo fragile(boolean fragile){
        return new cargo(dimensions,weight,address, property,registrationNumber, fragile);
    }
    public boolean getFragile() {
        return fragile;
    }
}

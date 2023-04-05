public class Dimensions {
    double final height;
    double final width ;
    double final length ;
    double volume;
    public Dimensions(double height,double width,double length) {
        this.length = length;
        this.width = width;
        this.height =height;
    }
    public Dimensions setLength(double length) {
        return new Demensions(length,width,height);
    }
    public double getLength() {
        return length;
    }
    public Dimensions setHeight(double height) {
        return new Demensions(length,width,height);
    }
    public double getHeight() {
        return height;
    }
    public Dimensions setWidth(double width) {
        return new Demensions(length,width,height);
    }
    public double getWidth() {
        return width;
    }
    public void volume(){
        volume = length * width * height;
    }
}

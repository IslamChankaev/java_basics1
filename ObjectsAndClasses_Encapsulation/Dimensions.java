public class Dimensions {
    double height;
    double width ;
    double length ;
    double volume;
    public Dimensions(double height,double width,double length) {
        this.length = length;
        this.width = width;
        this.height =height;
    }
    public Dimensions setLength(double length) {
        this.length = length;
        return null;
    }
    public double getLength() {
        return length;
    }
    public void setHeight(double height) {
        this.height = height;
    }
    public double getHeight() {
        return height;
    }
    public void setWidth(double width) {
        this.width = width;
    }
    public double getWidth() {
        return width;
    }
}

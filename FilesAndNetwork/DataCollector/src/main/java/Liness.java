public class Liness {

    private String name;
    private String number;

    public Liness(String name, String number) {
        this.name = name;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }


    @Override
    public String toString() {
        return "Lines{" +
                "lineName='" + name + '\'' +
                ", lineNumber='" + number + '\'' +
                '}';
    }
}

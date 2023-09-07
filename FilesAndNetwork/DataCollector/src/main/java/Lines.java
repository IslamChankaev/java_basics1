public class Lines {

    private String name;
    private String number;

    public Lines(String name, String number) {
        this.name = name;
        this.number = number;
    }

    @Override
    public String toString() {
        return "Lines{" +
                "lineName='" + name + '\'' +
                ", lineNumber='" + number + '\'' +
                '}';
    }
}

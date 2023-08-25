public class Lines {

    private String lineName;
    private String lineNumber;

    public Lines(String lineNumber, String lineName) {
    }

    public void setLineName(String lineName) {
        this.lineName = lineName;
    }
    public void setLineNumber(String lineNumber) {
        this.lineNumber = lineNumber;
    }
    public String getLineName() {
        return lineName;
    }
    public String getLineNumber() {
        return lineNumber;
    }

    @Override
    public String toString() {
        return "Lines{" +
                "lineName='" + lineName + '\'' +
                ", lineNumber='" + lineNumber + '\'' +
                '}';
    }
}


public class Station {
    private String nameStation;
    private String numberLine;
    private String dateOpen;
    private String depthStation;



    private boolean hasConnection;

    public Station(String nameStation) {
        this.nameStation = nameStation;
        this.numberLine = numberLine;
        this.dateOpen = dateOpen;
        this.depthStation = depthStation;
    }

    public void setNameStation(String nameStation) {
        this.nameStation = nameStation;
    }

    public void setNumberLine(String numberLine) {
        this.numberLine = numberLine;
    }

    public void setDateOpen(String dateOpen) {
        this.dateOpen = dateOpen;
    }

    public void setDepthStation(String depthStation) {
        this.depthStation = depthStation;
    }

    public void setHasConnection(boolean hasConnection) {
        this.hasConnection = hasConnection;
    }

    public String getNameStation() {
        return nameStation;
    }

    public String getNumberLine() {
        return numberLine;
    }

    public String getDateOpen() {
        return dateOpen;
    }

    public String getDepthStation() {
        return depthStation;
    }

    public boolean getHasConnection() {
        return hasConnection;
    }

    @Override
    public String toString() {
        return "Station{" +
                "nameStation='" + nameStation + '\'' +
                ", numberLine='" + numberLine + '\'' +
                ", dateOpen='" + dateOpen + '\'' +
                ", depthStation='" + depthStation + '\'' +
                '}';
    }



}

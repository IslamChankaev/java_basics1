import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import javax.sound.sampled.Line;
import java.util.List;

public class JsonStationsInfo {
    private JSONObject mainObject;
    private JSONArray stationsArray;
    private final String mainKey = "stations";

    private ParseHtmlPage parseHtmlPage = new ParseHtmlPage();
    private ParseJsonFile parseJsonFile = new ParseJsonFile();
    private ParseCsvFile parseCsvFile = new ParseCsvFile();

    private List<Station> stations = parseHtmlPage.getStations();
    private List<Liness> lines = parseHtmlPage.getLines();
    private List<StationDepth> stationsDepth = parseJsonFile.getStationsDepth();
    private List<StationDate> stationDates = parseCsvFile.getStationsDates();

    private JSONObject createJsonObject() {
        mainObject = new JSONObject();
        stationsArray = new JSONArray();
        for (int stationIndex = 0; stationIndex < stations.size(); stationIndex++) {
            JSONObject obj = new JSONObject();
            String etalonName = stations.get(stationIndex).getName();
            obj.put("name", etalonName);

            for (int lineIndex = 0; lineIndex < lines.size(); lineIndex++) {
                if (stations.get(stationIndex).getLine().equals(lines.get(lineIndex).getNumber())) {
                    String nameOfLine = lines.get(lineIndex).getNumber();
                    obj.put("line", nameOfLine);
                    }
                }
            for (int dateIndex = 0; dateIndex < stationDates.size(); dateIndex++) {
                if (stationDates.get(dateIndex).getName().equals(etalonName)) {
                    String dateStation = stationDates.get(dateIndex).getDate();
                    obj.put("date", dateStation);
                }
            }
            for (int depthIndex = 0; depthIndex < stationsDepth.size(); depthIndex++) {
                if (stationsDepth.get(depthIndex).getName().equals(etalonName)
                        && stationsDepth.get(depthIndex).getDepth() != "-0") {
                    String depthStation = stationsDepth.get(depthIndex).getDepth();
                    obj.put("depth", depthStation);
                }
            }
            obj.put("hacConnection", stations.get(stationIndex).getHasConnection());
            stationsArray.add(obj);
        }
        mainObject.put(mainKey, stationsArray);
        return mainObject;
    }

    public JsonStationsInfo() {
        createJsonObject();
    }
    public JSONObject getMainObject() {
        return mainObject;
    }
}

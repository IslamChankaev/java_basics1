import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ParseJsonFile {

    public List<String> jsonString;
    private List<StationDepth> stationDepths;
    private String sameName1 = "Смоленская";
    private String sameName2 = "Арбатская";
    private List<String> getJsonInString() {
        jsonString = new ArrayList<>();
        FileSearch filesSearch = new FileSearch();
        String[] paths = filesSearch.getJSONFilesAbsolutePath().split("\n");
        for (String path : paths) {
            try {
                jsonString.add(Files.readString(Paths.get(path)));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return jsonString;
    }
    public void parse(){
        JSONParser jsonParser = new JSONParser();
        stationDepths = new ArrayList<>();
        try {
        for (String string : getJsonInString()) {
            JSONArray jsonData = (JSONArray) jsonParser.parse(string);
            for (Object infoDepth : jsonData) {
                JSONObject stationDepth = (JSONObject) infoDepth;
                String name = (String) stationDepth.get("station_name");
                String depth = (String) stationDepth.get("depth");
                String depth1 = depth.replaceAll(",", ".");
                String depth2 = depth1.replaceAll("\\?", "-");
                stationDepths.add(new StationDepth(name, depth2));
            }
        }}catch (ParseException e){
            e.fillInStackTrace();
            e.printStackTrace();
        }

    }

    public List<StationDepth> getStationsDepth() {
        return stationDepths;
    }
    public ParseJsonFile(){
        parse();

    }



}

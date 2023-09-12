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
                e.fillInStackTrace();
            }
        }
        return jsonString;
    }
    public void parse(){
        stationDepths = new ArrayList<>();
        JSONParser jsonParser = new JSONParser();
        try {
        for (String string : getJsonInString()) {
            JSONArray jsonData = (JSONArray) jsonParser.parse(string);
            for (Object infoDepth : jsonData) {
                JSONObject stationDepth = (JSONObject) infoDepth;
                String name = (String) stationDepth.get("station_name");
                String depth = (String) stationDepth.get("depth");
                String depth1 = depth.replaceAll(",", ".");
                String depth2 = depth1.replaceAll("\\?", "-0");
                stationDepths.add(new StationDepth(name, depth2));
            }
        }}catch (ParseException e){
            e.fillInStackTrace();
            e.printStackTrace();
        }

    }
    private void listFormatted() {
        for (int i = 0; i < stationDepths.size(); i++) {
            String name = stationDepths.get(i).getName();
            Double depth = Double.parseDouble(stationDepths.get(i).getDepth());
            for (int j = 0; j < stationDepths.size(); j++) {
                String anotherName = stationDepths.get(j).getName();
                Double anotherDepth = Double.parseDouble(stationDepths.get(j).getDepth());
                if (name.equals(anotherName) && !name.equals(sameName1) && !name.equals(sameName2)) {
                    if (depth.compareTo(anotherDepth) > 0) {
                        stationDepths.remove(j);
                        } else {
                        stationDepths.remove(i);
                    }
                }
            }
        }
    }
    public List<StationDepth> getStationsDepth() {
        return stationDepths;
    }
    public ParseJsonFile(){
        parse();
        listFormatted();
    }



}

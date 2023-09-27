import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ParseCsvFile {
    private List<String> csvLines;
    private List<StationDate> stationsDates;
    public ParseCsvFile() {
        parse();

    }

    private void parse() {
        stationsDates = new ArrayList<>();
        List<String> lines = getCsvInLines();
        for (String line : lines) {
            String[] tokens = line.split(",");
            if (tokens.length != 2) {
                System.out.println("Wrong line = " + line);
            }
            stationsDates.add(new StationDate(tokens[0], tokens[1]));
        }
    }
    private List<String> getCsvInLines() {
        List<String> lines;
        csvLines = new ArrayList<>();
        FileSearch filesSearch = new FileSearch();
        String[] paths = filesSearch.getCSVFilesAbsolutePath().split("\n");
        for (String path : paths) {
            try {
                lines = Files.readAllLines(Path.of(path));
                lines.remove(0);
                csvLines.addAll(lines);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return csvLines;
    }

    public List<StationDate> getStationsDates() {
        return stationsDates;
    }
}

import java.io.File;
import java.util.List;

public class FileSearch {

    private final String folderPath = "stations-data/";
    private String JSONFilesAbsolutePath;
    private String CSVFilesAbsolutePath;

    private String getJSONFiles(String folderPath) {
        JSONFilesAbsolutePath = "";
        File folder = new File(folderPath);
        if (folder.isFile() && folder.getName().endsWith(".json")) {
            JSONFilesAbsolutePath += folder.getAbsolutePath() + "\n";
            }
        try {
            File[] files = folder.listFiles();
            for (File file : files) {
                JSONFilesAbsolutePath += getJSONFiles(file.getAbsolutePath());
                }
            } catch (NullPointerException e) {
            e.fillInStackTrace();
            }
        return JSONFilesAbsolutePath;
    }
    private String getCSVFiles(String folderPath) {
        CSVFilesAbsolutePath = "";
        File folder = new File(folderPath);
        if (folder.isFile() && folder.getName().endsWith(".csv")) {
            CSVFilesAbsolutePath += folder.getAbsolutePath() + "\n";
            }
        try {
            File[] files = folder.listFiles();
            for (File file : files) {
                CSVFilesAbsolutePath += getCSVFiles(file.getAbsolutePath());
                }
            } catch (NullPointerException e) {
            e.fillInStackTrace();
            }
        return CSVFilesAbsolutePath;
    }
    public FileSearch() {
        getJSONFiles(folderPath);
        getCSVFiles(folderPath);
    }
    public String getJSONFilesAbsolutePath() {
        return JSONFilesAbsolutePath;
    }
    public String getCSVFilesAbsolutePath() {
        return CSVFilesAbsolutePath;
    }
}

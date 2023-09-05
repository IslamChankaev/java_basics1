import java.io.File;
import java.util.List;

public class Datas {
    public void searchFile(File rootFile,List<File> fileList){
        if (rootFile.isDirectory()){
            File[] directoryFile = rootFile.listFiles();
            if (directoryFile != null){
                for (File file : directoryFile){
                    if (file.isDirectory()){
                        searchFile(file,fileList);
                    }else {
                        if(file.getName().toLowerCase().endsWith(".json")){
                            fileList.add(file);
                        }
                        if (file.getName().toLowerCase().endsWith(".csv")){
                            fileList.add(file);
                        }
                    }
                }
            }
        }

    }

}

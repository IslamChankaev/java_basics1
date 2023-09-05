import java.io.File;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
       Datas datas = new Datas();
       ArrayList<File> fileList = new ArrayList<>();
       datas.searchFile(new File("/Users/islamcankaev/Downloads/data"),fileList);
       for (File file : fileList){
           System.out.println(file.getAbsolutePath());
       }

    }

}

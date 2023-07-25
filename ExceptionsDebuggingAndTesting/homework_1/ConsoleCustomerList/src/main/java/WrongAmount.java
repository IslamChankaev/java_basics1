import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WrongAmount extends Exception{
    private String er;
    private String getEr(){return er;}
    public WrongAmount (String comand,String error){
        super(comand);
        er = error;
    }
}


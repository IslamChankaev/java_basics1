public class Arithmetic {
    private static String sum = "";
    private static String work = "";
    private static String max = "";
    private static String min = "";
    public static int i = 65;
    public static int f = 78;

    public static void main(String[] args){
        setSum();
        print("Сумма");
        clear();
        setWork();
        print("Произведение");
        clear1();
        setMax();
        print("Максимальное");
        clear2();
        setMin();
        print("Минимальное");
    }
    public static void setSum(){
        sum = sum + (i + f);

    }
    public static void setWork(){

        work = work + (i * f);
    }
    public static void setMax(){
        if(i > f){
            max = max + i;
        }else {
            max = max + f;
        }
    }
    public static void setMin(){
        if(i < f){
            max = max + i;
        }else {
            max = max + f;
        }
    }
    public static void clear(){
        sum = "";
    }
    public static void clear1(){
        sum = "";
        work = "";
    }
    public static void clear2(){
        sum = "";
        work = "";
        max = "";
    }
    public static void print(String title){
        System.out.println(title);
        System.out.println(sum);
        System.out.println(work);
        System.out.println(max);
        System.out.println(min);

    }


}


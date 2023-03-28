public class Arithmetic {
    private String sum = "";
    private String work = "";
    private String max = "";
    private String min = "";
    public int i = 65;
    public int f = 78;

    public void main(String[] args){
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
    public void setSum(){
        sum = sum + (i + f);

    }
    public void setWork(){

        work = work + (i * f);
    }
    public void setMax(){
        if(i > f){
            max = max + i;
        }else {
            max = max + f;
        }
    }
    public void setMin(){
        if(i < f){
            max = max + i;
        }else {
            max = max + f;
        }
    }
    public void clear(){
        sum = "";
    }
    public void clear1(){
        sum = "";
        work = "";
    }
    public void clear2(){
        sum = "";
        work = "";
        max = "";
    }
    public void print(String title){
        System.out.println(title);
        System.out.println(sum);
        System.out.println(work);
        System.out.println(max);
        System.out.println(min);

    }


}


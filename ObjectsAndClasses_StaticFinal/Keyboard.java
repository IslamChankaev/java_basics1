public class Keyboard {
    public final int weight;
    public final boolean presenceOfBacklight ;
    private final KeyboardType keyboardType;

    public Keyboard(int weight,boolean presenceOfBacklight,KeyboardType keyboardType){
        this.keyboardType = keyboardType;
        this.presenceOfBacklight = presenceOfBacklight;
        this.weight = weight;
    }
    public int getWeight(){return weight;}
    public boolean getPresenceOfBacklight(){return presenceOfBacklight;}
    public KeyboardType getKeyboardType(){return keyboardType;}
}

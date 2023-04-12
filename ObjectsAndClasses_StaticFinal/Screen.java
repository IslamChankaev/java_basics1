public class Screen {
    public final int diagonal;
    public final int weight;
    private final ScreenType screenType;

    public Screen(int diagonal,int weight,ScreenType ScreenType){
        this.diagonal = diagonal;
        this.screenType = ScreenType;
        this.weight =weight;
    }

    public int getWeight() {
        return weight;
    }

    public ScreenType getScreenType() {
        return screenType;
    }

    public int getDiagonal() {
        return diagonal;
    }
}

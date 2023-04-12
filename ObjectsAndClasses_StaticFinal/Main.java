public class Main {
    public static void main(String[] args){
        CPU cpu = new CPU(88,5,5,CPUType.encuwnc);
        RAM ram = new RAM(5,7,RAMType.dhcbccdc);
        informationAccumulator informationAccumulator =
                new informationAccumulator(5, 7, informationAccumulatorType.HDD);
        Screen screen = new Screen(5,9,ScreenType.IPS);
        Keyboard keyboard = new Keyboard(6, true,KeyboardType.jvnerjv);

        Computer computer = new Computer( "africa","computer",cpu , ram ,
                screen , informationAccumulator , keyboard );

        CPU cpu1 = new CPU(66,6,3,CPUType.iwecnwenc);
        RAM ram1 = new RAM(5,5,RAMType.cnsducn);
        informationAccumulator informationAccumulator1 =
                new informationAccumulator( 8, 8, informationAccumulatorType.SDD);
        Screen screen1 = new Screen(5,6,ScreenType.TN);
        Keyboard keyboard1 = new Keyboard(5,false ,KeyboardType.jbverv);

        Computer computer1 = new Computer("russia","computer1",cpu1,ram1,
                screen1,informationAccumulator1,keyboard1);

        System.out.println(computer);
        System.out.println(computer1);
    }
}

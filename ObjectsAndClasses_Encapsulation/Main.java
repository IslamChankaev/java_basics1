import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //      Elevator elevator = new Elevator(-3 , 26);
        //      while (true) {
        //          System.out.print("Введите номер этажа: ");
        //          int floor = new Scanner (System.in).nextInt();
        //          elevator.move(floor);
        //      }


        Demensions box = new Demensions(0.3,0.6,0.7);
        Demensions newBox =box.setLength(0.5);
        cargo cargo = new cargo(box,6,"не знаю",true,"g6yg5r6",true);
        cargo newBoxCargo = cargo.setDemensions(newBox);
        cargo newCargo = cargo.setAddress("так же не заю");
        cargo newWight = newCargo.setWeight(57);
        System.out.println(cargo);
        System.out.println(newWight);
        System.out.println(newBoxCargo);
    }
}
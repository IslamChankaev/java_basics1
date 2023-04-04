import java.util.Scanner;

public class Elevator {
    int currentFloor = 1;
    int minFloor = -3;
    int maxFloor = 26;

    public Elevator(){
        maxFloor = -3;
        maxFloor = 26;
    }

    public Elevator(int minFloor, int maxFloor) {
        minFloor = -3;
        maxFloor = 26;
    }

    public int getCurrentFloor(){
        return currentFloor;
    }
    public void moveDown() {
        currentFloor =currentFloor - 1;

    }
    public void moveUp(){
        currentFloor =  currentFloor + 1;

    }

    public void move(int floor){
        if (floor == currentFloor || floor < minFloor || floor > maxFloor){
            System.out.println("Ошибка");
        }
        System.out.println("Текущий этаж " + currentFloor);
        while (currentFloor != floor){
            if (currentFloor > floor){
                moveDown();
                System.out.println("Текущий этаж " + currentFloor);
            }
            if (currentFloor < floor){
                moveUp();
                System.out.println("Текущий этаж " + currentFloor);
            }
        }
    }
}
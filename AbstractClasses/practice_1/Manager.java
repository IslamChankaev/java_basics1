import java.util.Random;
public class Manager implements Employee{

    private int salary;

    private int fix = 60_000;

    private int randomPart = (int) (Math.random() * 10_000);

    Random random = new Random();

    private double bonus =(random.nextInt(25_000) + 115_000) * 0.05;
    public Manager(Company company){
        this.salary = (int) (fix + bonus + randomPart);
    }
    @Override
    public int getMonthSalary() {
        return salary;
    }
    public String toString() {
        return  "\n" +getClass().getName () + " " + "Зарплата:" + salary;
    }
}
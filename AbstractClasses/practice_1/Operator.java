public class Operator implements Employee{

    private int salary;

    private int fix = 30_000;

    private int randomPart = (int)(Math.random() * 10_000);
    public Operator(){
        this.salary = fix + randomPart;
    }
    @Override
    public int getMonthSalary() {
        return salary;
    }
    public String toString() {
        return  "\n" + getClass().getName () + " " +  "Зарплата:" + salary;
    }
}

public class TopManager implements Employee{

    private final Company company;

    private int salary;

    private int income;

    private int fix = 70_000;

    private double bonus = fix * 1.50;

    private int randomPart = (int)(Math.random() * 10_000);
    public TopManager(Company company){
        income = company.getIncome();
        if (income > 10_000_000){
            this.salary = (int) (randomPart + fix + bonus);
        }else {
            this.salary = randomPart + fix;
        }
        this.company = company;
    }
    @Override
    public int getMonthSalary() {
        return salary;
    }
    public String toString() {
        return  "\n" + getClass().getName () + " " +  "Зарплата:" + salary;
    }
}

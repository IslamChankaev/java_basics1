import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Company {
    public int income = 10_000_000;

    private ArrayList<Employee> company = new ArrayList();

    public void hire (Employee employee){company.add(employee);}

    public void hireAll(Collection<Employee> employees){company.addAll(employees);}

    public void fire(int index){company.remove(index);}

    public int getIncome () {return income;}

    public List<Employee> getTopSalaryStaff(int count) {
        ArrayList<Employee> companyTopSalary = new ArrayList<>();
        Collections.sort(company);
        for (int i = 0; i <= count; i++) {
            companyTopSalary.add(company.get(i++));
        }
        return companyTopSalary;
    }
    public List<Employee> getLowestSalaryStaff(int count) {
        ArrayList<Employee> companyLowesSalary = new ArrayList();
        Collections.sort (company);
        Collections.reverse(company);
        for (int i = 0; i <= count; i++) {
            companyLowesSalary.add(company.get(i++));
        }
        return companyLowesSalary;
    }
}

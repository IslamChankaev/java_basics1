
import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Students")
public class Students {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    private int age;

    @Column(name = "registration_date")
    private LocalDate registrationDate;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LinkedPurchaseList> linkedPurchaseLists = new ArrayList<>();

    public void addLinkedPurchaseList(LinkedPurchaseList linkedPurchaseLists ) {
        this.linkedPurchaseLists.add(linkedPurchaseLists);
        linkedPurchaseLists.setStudent(this);
    }
    public void removeLinkedPurchaseList(LinkedPurchaseList linkedPurchaseList){
        this.linkedPurchaseLists.remove(linkedPurchaseList);
        linkedPurchaseList.setStudent(null);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }
}

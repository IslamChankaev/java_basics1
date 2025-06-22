import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "PurchaseList")
public class PurchaseList {

    private String student_name;

    private String course_name;

    @JoinColumn(name = "price")
    private Course price;

    @Column(name = "subscription_date")
    private Subscriptions subscription_date;

    public String getStudent_name() {
        return student_name;
    }

    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }

    public String getCourse_name() {
        return course_name;
    }

    public void setCourse_name(String course_name) {
        this.course_name = course_name;
    }

    public Course getPrice() {
        return price;
    }

    public void setPrice(Course price) {
        this.price = price;
    }

    public Subscriptions getSubscription_date() {
        return subscription_date;
    }

    public void setSubscription_date(Subscriptions subscription_date) {
        this.subscription_date = subscription_date;
    }
}

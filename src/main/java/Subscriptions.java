import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "Subscriptions")
public class Subscriptions {

    private int student_id;

    private int course_id;

    @Column(name = "subscription_date")
    private LocalDate subscription_date;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "Subscriptions",
            joinColumns = {@JoinColumn(name = "course_id")},
            inverseJoinColumns = {@JoinColumn(name = "students_id")})
    private List<Students> students;

    public int getStudent_id() {
        return student_id;
    }

    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }

    public int getCourse_id() {
        return course_id;
    }

    public void setCourse_id(int course_id) {
        this.course_id = course_id;
    }

    public LocalDate getSubscription_date() {
        return subscription_date;
    }

    public void setSubscription_date(LocalDate subscription_date) {
        this.subscription_date = subscription_date;
    }

    public List<Students> getStudents() {
        return students;
    }

    public void setStudents(List<Students> students) {
        this.students = students;
    }
}

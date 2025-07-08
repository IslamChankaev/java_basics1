
import javax.persistence.*;
import java.sql.Date;
import java.util.List;
@Entity
@Table(name = "LinkedPurchaseList")
public class LinkedPurchaseList {

    @EmbeddedId
    private LinkedPurchaseListKey id;

    @ManyToOne
    @JoinColumn(name = "student_id",insertable=false,updatable=false)
    private Students student;

    @ManyToOne
    @JoinColumn(name = "course_id",insertable=false,updatable=false)
    private Course course;

    public LinkedPurchaseListKey getId() {
        return id;
    }

    public void setId(LinkedPurchaseListKey id) {
        this.id = id;
    }

    public Students getStudent() {
        return student;
    }

    public void setStudent(Students student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

}



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;


public class Main {
    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        try (SessionFactory sessionFactory = configuration.buildSessionFactory();
             Session session = sessionFactory.openSession()) {

            Transaction transaction = session.beginTransaction();

            List<PurchaseList> purchases = session.createQuery("FROM PurchaseList", PurchaseList.class).list();

            for (PurchaseList purchase : purchases) {
                Query<Students> studentQuery = session.createQuery(
                        "FROM Students WHERE name = :name", Students.class);
                studentQuery.setParameter("name", purchase.getStudentName());
                Students student = studentQuery.uniqueResult();

                Query<Course> courseQuery = session.createQuery(
                        "FROM Course WHERE name = :name", Course.class);
                courseQuery.setParameter("name", purchase.getCourseName());
                Course course = courseQuery.uniqueResult();

                if (student != null && course != null) {

                    LinkedPurchaseList linkedPurchase = new LinkedPurchaseList();

                    LinkedPurchaseListKey key = new LinkedPurchaseListKey();
                    key.setStudentId(student.getId());
                    key.setCourseId(course.getId());
                    linkedPurchase.setId(key);

                    linkedPurchase.setStudent(student);
                    linkedPurchase.setCourse(course);

                    session.persist(linkedPurchase);
                }
            }

            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

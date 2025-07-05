
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();
        Object result = session.createSQLQuery("SELECT 1").uniqueResult();
        session.getTransaction().commit();

        Transaction transaction = session.beginTransaction();

        List<PurchaseList> purchases = session.createQuery("FROM PurchaseList", PurchaseList.class).list();

        for (PurchaseList purchase : purchases) {

            Students students = (Students) session.createQuery("FROM Students WHERE name = :name")
                    .setParameter("name", purchase.getStudentName())
                    .uniqueResult();
            Course course = (Course) session.createQuery("FROM Course WHERE name = :name")
                    .setParameter("name", purchase.getCourseName())
                    .uniqueResult();

            if (students != null && course != null) {

                LinkedPurchaseList linkedPurchase = new LinkedPurchaseList();
                LinkedPurchaseListKey id = new LinkedPurchaseListKey();

                id.setStudentId(students.getId());
                id.setCourseId(course.getId());
                linkedPurchase.setId(id);
                session.persist(linkedPurchase);
            }
        }
        session.close();

    }
}

import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/skilbox";
         String user = "root";
        String password = "12345678";

        try {
             Connection connection = DriverManager.getConnection(url, user, password);
            String query =
                    "SELECT course_id, COUNT(*) / (MONTH(MAX(subscription_date)) - MONTH(MIN(subscription_date) + 1)) AS avg_sales_per_month " +
                            "FROM Subscriptions " +
                            "WHERE YEAR(subscription_date) = 2018 " +
                            "GROUP BY course_id";
             Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                 int courseId = resultSet.getInt("course_id");
                double avgSalesPerMonth = resultSet.getDouble("avg_sales_per_month");
                System.out.println("Course ID: " + courseId + ", Average Sales per Month: " + avgSalesPerMonth);
            }
            connection.close();
            resultSet.close();
            statement.close();
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}


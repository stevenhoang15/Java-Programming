import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class testSqlServer {
    public static void main(String[] args) {

        String url = "jdbc:sqlserver://localhost:1433;databaseName=QLHaiSan";
        String user = "sa";
        String password = "thanglongK";

        try {
            // Tải driver (tùy thuộc vào phiên bản JDBC driver, bạn có thể không cần phải làm điều này)
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            // Tạo kết nối
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=QLHaiSan;encrypt=true;trustServerCertificate=true", 
                "sa", "thanglongK");
            System.out.println("Connected to SQL Server!");

            // Thực hiện truy vấn ví dụ
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM HaiSan");

            while (rs.next()) {
                System.out.println("Column1: " + rs.getString("Column1"));
            }

            // Đóng kết nối
            conn.close();
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver không tìm thấy.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối cơ sở dữ liệu.");
            e.printStackTrace();
        }
    }
}
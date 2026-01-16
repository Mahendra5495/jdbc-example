import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcExample {
    public static void main(String[] args) throws Exception {
        String url = System.getenv("DB_URL");
        String user =  System.getenv("DB_USER");
        String password = System.getenv("DB_PASS");

        Connection conn = DriverManager.getConnection(url, user, password);

        System.out.println("Connected to database successfully");

        String sql = "select * from student";
        Statement statement = conn.createStatement();
        ResultSet rs = statement.executeQuery(sql);

        while(rs.next()){
            System.out.print(rs.getInt(1) + " ");
            System.out.print(rs.getString(2) + " ");
            System.out.print(rs.getString(3));
            System.out.println();
        }

        conn.close();
    }
}

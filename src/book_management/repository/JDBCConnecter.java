package book_management.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnecter {
    private static final String DRIVER_PATH="oracle.jdbc.driver.OracleDriver";
    private static final String URL="jdbc:oracle:thin:@localhost:1521/xe";
    // DB 계정 정보는 코드에 적지 않고 환경 변수 DB_USER, DB_PASSWORD로 넣습니다.
    private static final String USER_NAME=System.getenv("DB_USER");
    private static final String PASSWORD=System.getenv("DB_PASSWORD");
    private static Connection con;

    public static Connection getConnection() {
        try {
//        1. JDBC Driver Memory Loading
            Class.forName(DRIVER_PATH);
//        2. Connection
            con = DriverManager.getConnection(URL, USER_NAME, PASSWORD);
            System.out.println("Connection successded.");
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver Class not found.");
        } catch (SQLException e) {
            System.out.println("Connection failed");
        }

        return con;
    }

    public static void main(String[] args) {
        getConnection();
    }
}

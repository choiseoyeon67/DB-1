package db;

import com.mysql.cj.jdbc.MysqlConnectionPoolDataSource;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class PooledDataSource {

    private static DataSource dataSource;

    static {
        try {
            MysqlConnectionPoolDataSource ds = new MysqlConnectionPoolDataSource();
            ds.setURL("jdbc:mysql://localhost:3306/mydb?serverTimezone=Asia/Seoul&useSSL=false");
            ds.setUser("root");
            ds.setPassword("1024");

            dataSource = ds;
            System.out.println("커넥션 풀 생성 완");
        } catch (Exception e) {
            System.out.println("커넥션 풀 생성 실패...");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}

package dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;;

public class DBworker {
    private final String URL = "jdbc:mysql://localhost:3306/mydbtest?serverTimezone=UTC&useSSL=false";
    private final String USERNAME = "root";
    private final String PASSWORD = "root";

    private Connection connection;
    public DBworker(){
    try {
        connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
    } catch(SQLException e){
        e.printStackTrace();
    }
    }

    public Connection getConnection() {
        return connection;
    }
}

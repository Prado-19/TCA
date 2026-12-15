package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    private static final String URL = "jdbc:mysql://localhost:3306/tcb?allowPublicKeyRetrieval=true&useSSL=false";
    private static final String USER = "root";
    private static final String SENHA = "1792Dan0207#";

    public static Connection conectarBD() throws SQLException {
        return DriverManager.getConnection(URL, USER, SENHA);
    }
}

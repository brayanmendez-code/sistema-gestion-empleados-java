
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class cconexion {
    private String database_name = "empleados";
    private String user = "DB_USER";
    private String password = "DB_PASSWORD";
    private String url = "jdbc:mysql://localhost:3306/" + database_name;
    Connection conn = null;
    
    public Connection getConnection(){
        try{
            //obtener valor del driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //obtener la conexion 
            conn = DriverManager.getConnection(url, user, password);
        }catch(ClassNotFoundException e){
            System.err.println("A ocurrido un ClassNotFoundException " + e.getMessage());
        }catch(SQLException e){
            System.err.println("A ocurrido un SQLException " + e.getMessage());
        }
        return conn;
    }
}

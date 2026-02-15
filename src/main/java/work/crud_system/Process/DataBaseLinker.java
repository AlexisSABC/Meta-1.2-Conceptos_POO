package work.crud_system.Process;

import java.sql.Connection;
import java.sql.DriverManager;

public class DataBaseLinker {
    //Datos de conexion a Base de Datos
    private static final String URL = "jdbc:mariadb://localhost:3306/userBook";
    private static final String USER = "userBookII";
    private static final String PASSWORD = "passAB2";
    private Connection link;

    //Inicializar Base de Datos
    public DataBaseLinker(){
        try{
            Class.forName("org.mariadb.jdbc.Driver");
            link = DriverManager.getConnection(URL, USER, PASSWORD);

        }catch(Exception e){
            System.err.println("DataBase error: " + e);
        }
    }

    //Regresar conexion de Base de Datos
    public Connection getLink(){
        return link;
    }
}
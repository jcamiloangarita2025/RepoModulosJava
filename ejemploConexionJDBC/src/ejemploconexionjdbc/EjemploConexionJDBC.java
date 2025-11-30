/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package ejemploconexionjdbc;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author jcami
 */
public class EjemploConexionJDBC {

    public static void main(String[] args) {
        
        String usuario = "root";
        String password = "1234";
        String url =  "jdbc:mysql://localhost:3307/prueba";
        
        Connection conexion;
        Statement statement;
        ResultSet rs;
        
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException ex){
            Logger.getLogger(EjemploConexionJDBC.class.getName()).log(Level.SEVERE, null, ex);
        }
        try{
            conexion = DriverManager.getConnection(url,usuario,password);
            
            statement = conexion.createStatement();
            //statement.executeUpdate("INSERT INTO REGISTROS (CANTIDAD,TIPO,CATEGORIA,RESPONSABLE) "
            //        + "VALUES('125200','Gasto','Mercado Exito','Juan Angarita')");
            //statement.executeUpdate("UPDATE REGISTROS SET TIPO = 'Gasto' WHERE REGISTRO_ID = 1");
            statement.executeUpdate("DELETE FROM REGISTROS WHERE REGISTRO_ID = 2");
            
        rs = statement.executeQuery("SELECT * FROM REGISTROS");  
        rs.next();
        
        do{
            System.out.println(rs.getInt("registro_id")+ " : " + rs.getString("cantidad")+ " - " 
                    + rs.getString("responsable"));
        } while(rs.next());
        
        }catch(SQLException ex){
            Logger.getLogger(EjemploConexionJDBC.class.getName()).log(Level.SEVERE, null, ex);
        }       
    }    
}

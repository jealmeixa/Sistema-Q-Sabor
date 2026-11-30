/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Config;


import java.sql.*;

/**
 *
 * @author SAMSUNG
 */
public class ConectaDB {
   public static Connection conectar() throws ClassNotFoundException{
        //com.mysql.cj.jdbc.Driver
        Connection conn = null;
        try{
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/qsabor","root","");        
        }
        catch(SQLException ex){
            System.out.println("Erro - SQL: " + ex);
        }
        return conn;
    } 
}

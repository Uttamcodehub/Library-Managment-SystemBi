/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.managememt.system;

/**
 *
 * @author uttam
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestDB {
    public static void main(String[] args) {
        try {
            // Step 1: Load Driver (Java 8 me optional hai)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Step 2: Connection banao
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/test_db",  // apna database ka naam
                "root",
                "Darpan@12"   // jo tumne MySQL me password set kiya
            );

            System.out.println("✅ Database Connected Successfully!");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

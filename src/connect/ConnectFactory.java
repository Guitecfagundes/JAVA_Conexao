/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
/**
 *
 * @author marcelo
 */
public class ConnectFactory {
        public Connection getConnection(){
            try{
                return DriverManager.getConnection("jdbc:mysql://localhost:3306/conexaomysql","root","root");
            }
            catch (Exception e){
                JOptionPane.showMessageDialog(null,"Erro de conexão");
                return null;
                                               
            }
        }
    
}

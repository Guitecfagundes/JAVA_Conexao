/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conexao;

import connect.ConnectFactory;

public class Main {

   
    public static void main(String[] args) {
        
       try{
        
            ConnectFactory a = new ConnectFactory();
            a.getConnection();
            System.out.println("Conectado com sucesso");
            
        }catch (Exception e){
            System.out.println("Programa não conectado");
    }
        
    }
    
}

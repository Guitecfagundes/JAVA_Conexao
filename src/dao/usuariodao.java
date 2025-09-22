
package dao;

import connect.ConnectFactory;
import java.sql.Connection;
import model.Usuario;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;
import javax.swing.JOptionPane;

public class usuariodao {
    private Connection con;

    public usuariodao() {
        
        this.con = new ConnectFactory().getConnection();
        
    }
    
    public void cadastrarUsuario(Usuario a) throws SQLException{
        
        String sql;
    sql = "Insert into usuario (nome,cpf,nascimento) values (?,?,?)";
        
                    
           try( PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setString(1, a.getNome());
            ps.setString(2, a.getCpf());
            LocalDate data = a.getNascimento();
            Date sqlData = java.sql.Date.valueOf(data);
            ps.setDate(3,(java.sql.Date) sqlData);
            ps.execute();
            ps.close();

            JOptionPane.showMessageDialog(null, "Usuário cadastrado com sucesso");
        
   }catch (Exception e) {
    
           JOptionPane.showMessageDialog(null, "Usuário não cadastrado");
        
    }
    
    }
    
}
    


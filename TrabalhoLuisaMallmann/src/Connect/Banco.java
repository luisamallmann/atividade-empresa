package Connect;

import static java.lang.System.exit;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author luisa
 */
public class Banco {
    public boolean banco_ok = true;
    public Connection obtemConexao() throws SQLException{
        String base = "empresa_lm";
        String usuario = "root";
        String senha = "";
        try{
            return (Connection) DriverManager.getConnection("jdbc:mysql://localhost/3306/"+base,usuario,senha);
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null,"Problemas na Conexão com o Banco de Dados"+e);
            banco_ok = false;
            exit(0);
        }
        return null;
    }
}

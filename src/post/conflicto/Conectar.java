
package post.conflicto;

import java.awt.HeadlessException;
import java.sql.*;
import javax.swing.*;
import javax.swing.JOptionPane;


public class Conectar {
    Connection conect = null;
    
    public Connection conexion()
    {
        try{
            //Class.forName("org.gjt.mm.mysql.Driver");
            Class.forName("com.mysql.jdbc.Driver");
            conect = DriverManager.getConnection("jdbc:mysql://127.0.0.1/post-conflicto","root","");
            JOptionPane.showMessageDialog(null, "conectado");
        }catch(ClassNotFoundException | SQLException | HeadlessException e){
            JOptionPane.showMessageDialog(null, "Error" +e);
        }
        return conect;
    }
}



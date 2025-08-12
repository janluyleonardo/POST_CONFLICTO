
package post.conflicto;

import static java.lang.Class.forName;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;


public class OFERTASTRABAJO extends javax.swing.JFrame {

    String Mensaje;
    public OFERTASTRABAJO() {
        initComponents();
        this.setLocationRelativeTo(this);
//        this.Cbox_vacantes.removeAllItems();
                    
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jsp_pantalla = new javax.swing.JScrollPane();
        txt_vacantes = new javax.swing.JTextArea();
        jbl_ofertas = new javax.swing.JLabel();
        btn_salir = new javax.swing.JButton();
        btn_inicio = new javax.swing.JButton();
        btn_aceptar = new javax.swing.JButton();
        jbl_vacante = new javax.swing.JLabel();
        Cbox_vacantes = new javax.swing.JComboBox<>();

        txt_vacantes.setColumns(20);
        txt_vacantes.setRows(5);
        jsp_pantalla.setViewportView(txt_vacantes);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jbl_ofertas.setText("OFERTAS DE TRABAJO ");

        btn_salir.setText("SALIR");
        btn_salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_salirActionPerformed(evt);
            }
        });

        btn_inicio.setText("INICIO");
        btn_inicio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_inicioMouseClicked(evt);
            }
        });
        btn_inicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_inicioActionPerformed(evt);
            }
        });

        btn_aceptar.setText("ACEPTAR");
        btn_aceptar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_aceptarActionPerformed(evt);
            }
        });

        Cbox_vacantes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "AUXILIAR DE BODEGA", "MENSAJERO EN BICICLETA", "AUXILIAR DE LAVADO", "AUXILIAR DE CAMIONETA", "SERVICIOS GENERALES", "CARPINTERO" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jbl_ofertas)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Cbox_vacantes, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btn_inicio)
                        .addGap(96, 96, 96)
                        .addComponent(btn_aceptar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45, Short.MAX_VALUE)
                        .addComponent(btn_salir))
                    .addComponent(jbl_vacante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(86, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbl_ofertas, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Cbox_vacantes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jbl_vacante, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 258, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_inicio)
                    .addComponent(btn_aceptar)
                    .addComponent(btn_salir))
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

   
    private void btn_salirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_salirActionPerformed
     this.dispose();
    }//GEN-LAST:event_btn_salirActionPerformed

    private void btn_inicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_inicioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_inicioActionPerformed

    private void btn_inicioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_inicioMouseClicked
        entrada ce = new entrada ();
        ce.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_inicioMouseClicked

    private void btn_aceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_aceptarActionPerformed
        
        String Mensaje ="Requisitos para esta vacante";
//        Mensaje = Mensaje+" " +Cbox_vacantes.getSelectedItem().toString();
        jbl_vacante.setText(Mensaje);
        txt_vacantes.setText("");
   
        
//        try {
//                Connection con= DriverManager.getConnection("jdbc:mysql://127.0.0.1/post-conflicto","root","");//se genere el enlace con la db
//                Statement Sent= con.createStatement();
//                ResultSet Res= Sent.executeQuery("SELECT * FROM `vacantes`");//en este se pone el nombre de la tabla
//                while (Res.next()){
//                   /* this.Cbox_vacantes.addItem(Res.getString("Nombre vacante"));//aca se le pone el nombre de la columna
//                   txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
//                        + "3. Diploma de bachiller original\n4. Disponibilidad de domongo"); 
//                   */
//                }
//                
//        } catch (SQLException ex) {
//            Logger.getLogger(OFERTASTRABAJO.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        
//          try {
//                Connection con= DriverManager.getConnection("jdbc:mysql://127.0.0.1/post-conflicto","root","");//se genere el enlace con la db
//                Statement Sent= con.createStatement();
//                ResultSet Res= Sent.executeQuery("SELECT * FROM `requisitos.tabla`");//en este se pone el nombre de la tabla
//                  
//                while(Res.next()){
//                   String r = txt_vacantes.getText(); 
//                 txt_vacantes.setText(r+"\n"+Res.getString("requisitos"));//aca se le pone el nombre de la columna
//                   
//                }
//                
//        } catch (SQLException ex) {
//            Logger.getLogger(OFERTASTRABAJO.class.getName()).log(Level.SEVERE, null, ex);
//        }
        
        
            
            
            /*
  
                    txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\n4.--------");}
                if (Cbox_vacantes.getSelectedItem()!="Mensajero en bicicleta"){
            txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\n4.--------");
        }else {
                    txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\n4.--------");
                }
                if (Cbox_vacantes.getSelectedItem()!="Auxiliar de lavado"){
            txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\n4.//////////");
        }else {
                    txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\n4.--------");
                }
                if (Cbox_vacantes.getSelectedItem()!="auxiliar de camioneta"){
            txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\n4.**********");
        }else {
                    txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\n4.--------");
                }
                if (Cbox_vacantes.getSelectedItem()!="Servicios generales"){
            txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\n+++++++++++");
        }else {
                    txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\n4.--------");
                }
                if (Cbox_vacantes.getSelectedItem()!="Carpintero"){
            txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\n&&&&&&&&&&&");
        }else {
                    txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\n4.--------");
                }
                if (Cbox_vacantes.getSelectedItem()!="Medico"){
            txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\nººººººººººººººº");
        }else { txt_vacantes.setText("1. Cedula de ciudadania original\n2. Fotocopia de la cedula ampliada al 150%\n"
                    + "3. Diploma de bachiller original\n$$$$$$$$$$$$$$$$$");*/
        
                
    }//GEN-LAST:event_btn_aceptarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(OFERTASTRABAJO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(OFERTASTRABAJO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(OFERTASTRABAJO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(OFERTASTRABAJO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new OFERTASTRABAJO().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> Cbox_vacantes;
    private javax.swing.JButton btn_aceptar;
    private javax.swing.JButton btn_inicio;
    private javax.swing.JButton btn_salir;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jbl_ofertas;
    private javax.swing.JLabel jbl_vacante;
    private javax.swing.JScrollPane jsp_pantalla;
    private javax.swing.JTextArea txt_vacantes;
    // End of variables declaration//GEN-END:variables
}

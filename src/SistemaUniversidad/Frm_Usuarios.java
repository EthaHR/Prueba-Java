
package SistemaUniversidad;
import java.sql.*;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class Frm_Usuarios extends javax.swing.JFrame {
    /*Modelo para Jlist (listas visuales)*/
    DefaultListModel modelo1 = new DefaultListModel(); //Codigo para escuela
    DefaultListModel modelo2 = new DefaultListModel(); //Nombre de escuela
    DefaultListModel modelo3 = new DefaultListModel(); // Nombre Facultad
    DefaultListModel modelo4 = new DefaultListModel();
    
    //Objeto de conexion con la bd (versión por instancia, mas flexible)
    Conexion_BD conexionBD;

    
    public Frm_Usuarios() {
        initComponents();
        this.setLocationRelativeTo(null);
        conexionBD = new Conexion_BD(); // Se crea la conexion al inciar lel formulario
        
        // Sincronizar selección entre los JList
        JListCodigo.addListSelectionListener((javax.swing.event.ListSelectionEvent evt) -> {
            int index = JListCodigo.getSelectedIndex();
            if (index != -1) {
                JListUsuario.setSelectedIndex(index);
                JListPassword.setSelectedIndex(index);
                JListCargo.setSelectedIndex(index);
            }
        });
        
        // Sincronizar desde la lista de Escuela
        JListUsuario.addListSelectionListener((javax.swing.event.ListSelectionEvent evt) -> {
            // getValueIsAdjusting evita que el evento se dispare dos veces mientras arrastras el mouse
            if (!evt.getValueIsAdjusting()) { 
                int index = JListUsuario.getSelectedIndex();
                if (index != -1) {
                    JListCodigo.setSelectedIndex(index);
                    JListPassword.setSelectedIndex(index);
                    JListCargo.setSelectedIndex(index);
                }
            }
        });

        // Sincronizar desde la lista de Facultad
        JListPassword.addListSelectionListener((javax.swing.event.ListSelectionEvent evt) -> {
            if (!evt.getValueIsAdjusting()) {
                int index = JListPassword.getSelectedIndex();
                if (index != -1) {
                    JListCodigo.setSelectedIndex(index);
                    JListUsuario.setSelectedIndex(index);
                    JListCargo.setSelectedIndex(index);
                }
            }
        });
        
        // Sincronizar desde la lista de Facultad
        JListCargo.addListSelectionListener((javax.swing.event.ListSelectionEvent evt) -> {
            if (!evt.getValueIsAdjusting()) {
                int index = JListCargo.getSelectedIndex();
                if (index != -1) {
                    JListCodigo.setSelectedIndex(index);
                    JListUsuario.setSelectedIndex(index);
                    JListPassword.setSelectedIndex(index);
                }
            }
        });
    }
    
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        JListPassword = new javax.swing.JList<>();
        jScrollPane6 = new javax.swing.JScrollPane();
        JListCargo = new javax.swing.JList<>();
        jScrollPane7 = new javax.swing.JScrollPane();
        JListCodigo = new javax.swing.JList<>();
        jLabel8 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        BTNCerrar = new javax.swing.JButton();
        BTNMostrarUsuarios = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        JListUsuario = new javax.swing.JList<>();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        JListEscuelas1 = new javax.swing.JList<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("<<Ver Escuelas Profesionales>>");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setText("Usuarios");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, 270, 40));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        JListPassword.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        JListPassword.setForeground(new java.awt.Color(0, 0, 153));
        jScrollPane3.setViewportView(JListPassword);

        jPanel1.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 150, 310, 240));

        JListCargo.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        JListCargo.setForeground(new java.awt.Color(0, 0, 153));
        jScrollPane6.setViewportView(JListCargo);

        jPanel1.add(jScrollPane6, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 150, 350, 240));

        JListCodigo.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        JListCodigo.setForeground(new java.awt.Color(0, 0, 153));
        jScrollPane7.setViewportView(JListCodigo);

        jPanel1.add(jScrollPane7, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 150, 120, 240));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("PASSWORD");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 120, 130, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("NOMBRE DEL CARGO");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 120, 160, -1));

        BTNCerrar.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        BTNCerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/Salir.png"))); // NOI18N
        BTNCerrar.setText("CERRAR");
        BTNCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCerrarActionPerformed(evt);
            }
        });
        jPanel1.add(BTNCerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 400, 190, 60));

        BTNMostrarUsuarios.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        BTNMostrarUsuarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/Buscar.png"))); // NOI18N
        BTNMostrarUsuarios.setText("MOSTRAR USUARIOS");
        BTNMostrarUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNMostrarUsuariosActionPerformed(evt);
            }
        });
        jPanel1.add(BTNMostrarUsuarios, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 30, 200, 50));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("CODIGO");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 120, -1, -1));

        JListUsuario.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        JListUsuario.setForeground(new java.awt.Color(0, 0, 153));
        jScrollPane2.setViewportView(JListUsuario);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, 70, 240));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("ID USUARIOS");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 100, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 980, 480));

        JListEscuelas1.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        JListEscuelas1.setForeground(new java.awt.Color(0, 0, 153));
        jScrollPane4.setViewportView(JListEscuelas1);

        getContentPane().add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 150, 310, 240));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("PASSWORD");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 120, 130, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("PASSWORD");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 120, 130, -1));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("PASSWORD");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 120, 130, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTNMostrarUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNMostrarUsuariosActionPerformed
        //Limpiar lista antes de mostrar nuevos datos
        modelo1.clear();
        modelo2.clear();
        modelo3.clear();
        modelo4.clear();
        
        //Asignar modelos a los JList visuales
        JListUsuario.setModel(modelo1);
        JListCodigo.setModel(modelo2);
        JListPassword.setModel(modelo3);
        JListCargo.setModel(modelo4);
        
        try {
            ResultSet rs = conexionBD.listarUsuarios(); // Obtener la vista de la clase conexion Conexion_BD
            //LEnar los modelos con los datos obtenidos
            while(rs.next()){
                modelo1.addElement(rs.getString("ID"));
                modelo2.addElement(rs.getString("Login"));
                modelo3.addElement(rs.getString("Clave"));
                modelo4.addElement(rs.getString("Cargo"));
                
            }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Error al mostrar resultados: \n"+e.getMessage());
        }
    }//GEN-LAST:event_BTNMostrarUsuariosActionPerformed

    private void BTNCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCerrarActionPerformed
        int respuesta = javax.swing.JOptionPane.showConfirmDialog(
            this, 
            "¿Estás seguro de que quieres cerrar la aplicación?", 
            "Confirmar salida", 
            javax.swing.JOptionPane.YES_NO_OPTION, 
            javax.swing.JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            System.exit(0); // Cierra todo el programa
        }   
    }//GEN-LAST:event_BTNCerrarActionPerformed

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
            java.util.logging.Logger.getLogger(Frm_Usuarios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Frm_Usuarios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Frm_Usuarios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Frm_Usuarios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Frm_Usuarios().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNCerrar;
    private javax.swing.JButton BTNMostrarUsuarios;
    private javax.swing.JList<String> JListCargo;
    private javax.swing.JList<String> JListCodigo;
    private javax.swing.JList<String> JListEscuelas1;
    private javax.swing.JList<String> JListPassword;
    private javax.swing.JList<String> JListUsuario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    // End of variables declaration//GEN-END:variables
}


package SistemaUniversidad;
import java.sql.*;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class Frm_EscuelasProfesionales extends javax.swing.JFrame {
    /*Modelo para Jlist (listas visuales)*/
    DefaultListModel modelo1 = new DefaultListModel(); //Codigo para escuela
    DefaultListModel modelo2 = new DefaultListModel(); //Nombre de escuela
    DefaultListModel modelo3 = new DefaultListModel(); // Nombre Facultad
    
    //Objeto de conexion con la bd (versión por instancia, mas flexible)
    Conexion_BD conexionBD;

    
    public Frm_EscuelasProfesionales() {
        initComponents();
        this.setLocationRelativeTo(null);
        conexionBD = new Conexion_BD(); // Se crea la conexion al inciar lel formulario
        
        // Sincronizar selección entre los JList
        JListCodigo.addListSelectionListener((javax.swing.event.ListSelectionEvent evt) -> {
            int index = JListCodigo.getSelectedIndex();
            if (index != -1) {
                JListEscuela.setSelectedIndex(index);
                JListFacultad.setSelectedIndex(index);
            }
        });
        
        // Sincronizar desde la lista de Escuela
        JListEscuela.addListSelectionListener((javax.swing.event.ListSelectionEvent evt) -> {
            // getValueIsAdjusting evita que el evento se dispare dos veces mientras arrastras el mouse
            if (!evt.getValueIsAdjusting()) { 
                int index = JListEscuela.getSelectedIndex();
                if (index != -1) {
                    JListCodigo.setSelectedIndex(index);
                    JListFacultad.setSelectedIndex(index);
                }
            }
        });

        // Sincronizar desde la lista de Facultad
        JListFacultad.addListSelectionListener((javax.swing.event.ListSelectionEvent evt) -> {
            if (!evt.getValueIsAdjusting()) {
                int index = JListFacultad.getSelectedIndex();
                if (index != -1) {
                    JListCodigo.setSelectedIndex(index);
                    JListEscuela.setSelectedIndex(index);
                }
            }
        });
    }
    
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        BTNMostrarEscuelas = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        JListCodigo = new javax.swing.JList<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        JListEscuela = new javax.swing.JList<>();
        jScrollPane3 = new javax.swing.JScrollPane();
        JListFacultad = new javax.swing.JList<>();
        BTNCerrar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("<<Ver Escuelas Profesionales>>");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setText("ESCUELAS PROFESIONALES.");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, 270, 40));

        BTNMostrarEscuelas.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        BTNMostrarEscuelas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/Buscar.png"))); // NOI18N
        BTNMostrarEscuelas.setText("MOSTRAR ESCUELAS");
        BTNMostrarEscuelas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNMostrarEscuelasActionPerformed(evt);
            }
        });
        getContentPane().add(BTNMostrarEscuelas, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 20, 200, 50));

        JListCodigo.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        JListCodigo.setForeground(new java.awt.Color(0, 0, 153));
        jScrollPane1.setViewportView(JListCodigo);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 60, 240));

        JListEscuela.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        JListEscuela.setForeground(new java.awt.Color(0, 0, 153));
        jScrollPane2.setViewportView(JListEscuela);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 150, 290, 240));

        JListFacultad.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        JListFacultad.setForeground(new java.awt.Color(0, 0, 153));
        jScrollPane3.setViewportView(JListFacultad);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 150, 310, 240));

        BTNCerrar.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        BTNCerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/Salir.png"))); // NOI18N
        BTNCerrar.setText("CERRAR");
        BTNCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCerrarActionPerformed(evt);
            }
        });
        getContentPane().add(BTNCerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 410, 190, 60));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("CODIGO");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, -1, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Escuelas profecionales");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 120, 180, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Facultad");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 120, 130, -1));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 700, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 480, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 700, 480));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTNMostrarEscuelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNMostrarEscuelasActionPerformed
        //Limpiar lista antes de mostrar nuevos datos
        modelo1.clear();
        modelo2.clear();
        modelo3.clear();
        
        //Asignar modelos a los JList visuales
        JListCodigo.setModel(modelo1);
        JListEscuela.setModel(modelo2);
        JListFacultad.setModel(modelo3);
        
        try {
            ResultSet rs = conexionBD.listarEscuelasProfecionales(); // Obtener la vista de la clase conexion Conexion_BD
            //LEnar los modelos con los datos obtenidos
            while(rs.next()){
                modelo1.addElement(rs.getString("Codigo_Escuela"));
                modelo2.addElement(rs.getString("Nombre_Escuela"));
                modelo3.addElement(rs.getString("Nombre_Facultad"));
                
            }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Error al mostrar resultados: \n"+e.getMessage());
        }
    }//GEN-LAST:event_BTNMostrarEscuelasActionPerformed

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
            java.util.logging.Logger.getLogger(Frm_EscuelasProfesionales.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Frm_EscuelasProfesionales.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Frm_EscuelasProfesionales.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Frm_EscuelasProfesionales.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Frm_EscuelasProfesionales().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNCerrar;
    private javax.swing.JButton BTNMostrarEscuelas;
    private javax.swing.JList<String> JListCodigo;
    private javax.swing.JList<String> JListEscuela;
    private javax.swing.JList<String> JListFacultad;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    // End of variables declaration//GEN-END:variables
}

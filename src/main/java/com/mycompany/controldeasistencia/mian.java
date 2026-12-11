
package com.mycompany.controldeasistencia;

import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.YES_NO_OPTION;


public class mian extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(mian.class.getName());

        public mian() {
        initComponents();
        cargarTablaClases();
        this.setLocationRelativeTo(null);

        LoginJD login = new LoginJD(this, true);
        login.setLocationRelativeTo(this);
        login.setVisible(true);

        if (!login.isAutenticado()) {
            System.exit(0);
        }
    }
    

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenuItem3 = new javax.swing.JMenuItem();
        jMenuBar2 = new javax.swing.JMenuBar();
        jMenu5 = new javax.swing.JMenu();
        jMenu6 = new javax.swing.JMenu();
        jRadioButtonMenuItem2 = new javax.swing.JRadioButtonMenuItem();
        jPanel1 = new javax.swing.JPanel();
        btnEnviarCorreo = new javax.swing.JButton();
        btnJustificarFalta = new javax.swing.JButton();
        btnConsultarHistorial = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClases = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnCerrarSesion = new javax.swing.JButton();
        mnuCatalogos = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem4 = new javax.swing.JMenuItem();
        jMenuItem5 = new javax.swing.JMenuItem();
        jMenuItem6 = new javax.swing.JMenuItem();
        MenuSalir = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenuItem7 = new javax.swing.JMenuItem();
        jMenuItem8 = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        jRadioButtonMenuItem1 = new javax.swing.JRadioButtonMenuItem();
        jMenu4 = new javax.swing.JMenu();
        jMenu7 = new javax.swing.JMenu();

        jMenuItem1.setText("jMenuItem1");

        jMenuItem2.setText("jMenuItem2");

        jMenuItem3.setText("jMenuItem3");

        jMenu5.setText("File");
        jMenuBar2.add(jMenu5);

        jMenu6.setText("Edit");
        jMenuBar2.add(jMenu6);

        jRadioButtonMenuItem2.setSelected(true);
        jRadioButtonMenuItem2.setText("jRadioButtonMenuItem2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnEnviarCorreo.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnEnviarCorreo.setText("Enviar Correo");
        btnEnviarCorreo.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnEnviarCorreo.addActionListener(this::btnEnviarCorreoActionPerformed);

        btnJustificarFalta.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnJustificarFalta.setText("Justificar Falta");
        btnJustificarFalta.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnJustificarFalta.addActionListener(this::btnJustificarFaltaActionPerformed);

        btnConsultarHistorial.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnConsultarHistorial.setText("Consultar Historial");
        btnConsultarHistorial.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnConsultarHistorial.addActionListener(this::btnConsultarHistorialActionPerformed);

        tblClases.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        tblClases.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "N.Clase", "Nombre Clase", "Fecha", "Hora Inicio", "Hora Fin", "Aula", "Registro"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.Object.class, java.lang.Float.class, java.lang.Float.class, java.lang.Integer.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblClases.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblClasesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblClases);
        if (tblClases.getColumnModel().getColumnCount() > 0) {
            tblClases.getColumnModel().getColumn(0).setHeaderValue("N.Clase");
            tblClases.getColumnModel().getColumn(1).setHeaderValue("Nombre Clase");
            tblClases.getColumnModel().getColumn(2).setHeaderValue("Fecha");
            tblClases.getColumnModel().getColumn(3).setHeaderValue("Hora Inicio");
            tblClases.getColumnModel().getColumn(4).setHeaderValue("Hora Fin");
            tblClases.getColumnModel().getColumn(5).setHeaderValue("Aula");
            tblClases.getColumnModel().getColumn(6).setHeaderValue("Registro");
        }

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ison.png"))); // NOI18N
        jLabel1.setText("IQZON");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setText("Menu Principal");

        jLabel3.setText("Listaclase");

        btnCerrarSesion.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnCerrarSesion.setText("Cerrar Sesión");
        btnCerrarSesion.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnCerrarSesion.addActionListener(this::btnCerrarSesionActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCerrarSesion))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jLabel2)
                                .addGap(306, 306, 306)
                                .addComponent(btnEnviarCorreo)
                                .addGap(45, 45, 45)
                                .addComponent(btnJustificarFalta)
                                .addGap(34, 34, 34)
                                .addComponent(btnConsultarHistorial))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 916, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(422, 422, 422)
                                .addComponent(jLabel3)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        jPanel1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnConsultarHistorial, btnEnviarCorreo, btnJustificarFalta});

        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCerrarSesion))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEnviarCorreo)
                    .addComponent(btnJustificarFalta)
                    .addComponent(btnConsultarHistorial)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addGap(5, 5, 5)
                .addComponent(jScrollPane1)
                .addGap(22, 22, 22))
        );

        jMenu1.setText("File");

        jMenuItem4.setText("jMenuItem4");
        jMenu1.add(jMenuItem4);

        jMenuItem5.setText("Carreras");
        jMenuItem5.addActionListener(this::jMenuItem5ActionPerformed);
        jMenu1.add(jMenuItem5);

        jMenuItem6.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_C, java.awt.event.InputEvent.ALT_DOWN_MASK));
        jMenuItem6.setText("Cerrar Sesion");
        jMenuItem6.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jMenuItem6.addActionListener(this::jMenuItem6ActionPerformed);
        jMenu1.add(jMenuItem6);

        MenuSalir.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_P, java.awt.event.InputEvent.ALT_DOWN_MASK | java.awt.event.InputEvent.SHIFT_DOWN_MASK | java.awt.event.InputEvent.CTRL_DOWN_MASK));
        MenuSalir.setText("salir");
        MenuSalir.addActionListener(this::MenuSalirActionPerformed);
        jMenu1.add(MenuSalir);

        mnuCatalogos.add(jMenu1);

        jMenu2.setText("Edit");

        jMenuItem7.setText("jMenuItem7");
        jMenu2.add(jMenuItem7);

        jMenuItem8.setText("jMenuItem8");
        jMenu2.add(jMenuItem8);

        mnuCatalogos.add(jMenu2);

        jMenu3.setText("jMenu3");

        jRadioButtonMenuItem1.setSelected(true);
        jRadioButtonMenuItem1.setText("jRadioButtonMenuItem1");
        jMenu3.add(jRadioButtonMenuItem1);

        mnuCatalogos.add(jMenu3);

        jMenu4.setText("jMenu4");
        mnuCatalogos.add(jMenu4);

        jMenu7.setText("jMenu7");
        mnuCatalogos.add(jMenu7);

        setJMenuBar(mnuCatalogos);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnJustificarFaltaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJustificarFaltaActionPerformed
    int fila = tblClases.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una clase", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String materia = tblClases.getValueAt(fila, 1).toString();
        String matricula = JOptionPane.showInputDialog(this, "Matricula del alumno (" + materia + "):", "Justificar falta", JOptionPane.QUESTION_MESSAGE);
        if (matricula == null || matricula.trim().isEmpty()) return;

        String alumno = JOptionPane.showInputDialog(this, "Nombre del alumno:", "Justificar falta", JOptionPane.QUESTION_MESSAGE);
        if (alumno == null || alumno.trim().isEmpty()) return;

        String motivo = JOptionPane.showInputDialog(this, "Motivo de la justificacion:", "Justificar falta", JOptionPane.QUESTION_MESSAGE);
        if (motivo == null || motivo.trim().isEmpty()) return;

        String url = "jdbc:mysql://localhost:3306/controldeasistencia";
        String sql = "INSERT INTO asistencias (matricula, alumno, materia, fecha, estado, motivo) VALUES (?, ?, ?, CURDATE(), 'Justificada', ?)";

        try (java.sql.Connection con = java.sql.DriverManager.getConnection(url, "root", "");
             java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, matricula.trim());
            ps.setString(2, alumno.trim());
            ps.setString(3, materia);
            ps.setString(4, motivo.trim());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Falta justificada");

        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar:\n" + ex.getMessage(), "Error MySQL", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnJustificarFaltaActionPerformed

    private void btnEnviarCorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnviarCorreoActionPerformed
        EnviarCorreoJD ventana = new EnviarCorreoJD(this,true);
        System.out.println("abriendo ventana");
        ventana.setVisible(true);
        System.out.println("codigo continuando");
        System.out.println("Cargando tabla");
    }//GEN-LAST:event_btnEnviarCorreoActionPerformed

    private void MenuSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MenuSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_MenuSalirActionPerformed

    private void jMenuItem6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem6ActionPerformed
       int respuesta = JOptionPane.showConfirmDialog(this,"estas seguro que quieres cerrarlo pa chau👻","cerrando sexchop",YES_NO_OPTION);
       
       if (respuesta==0){
        this.setVisible(false);
       
        LoginJD ventanaLoginJD = new LoginJD(this,true);
        ventanaLoginJD.setVisible(true);
       this.setVisible(true);
       }
    }//GEN-LAST:event_jMenuItem6ActionPerformed

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
    int respuesta = JOptionPane.showConfirmDialog(this,"estas seguro que quieres cerrarlo pa chau👻","cerrando sexchop",YES_NO_OPTION);
       
    if (respuesta==0){
      this.setVisible(false);
       
      LoginJD ventanaLoginJD = new LoginJD(this,true);
      ventanaLoginJD.setVisible(true);
      this.setVisible(true);
    }    
    }//GEN-LAST:event_btnCerrarSesionActionPerformed

    private void btnConsultarHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarHistorialActionPerformed
    String url = "jdbc:mysql://localhost:3306/controldeasistencia";
        String sql = "SELECT matricula, alumno, materia, fecha, estado, motivo FROM asistencias ORDER BY id DESC";
        StringBuilder sb = new StringBuilder("Historial de Asistencias y Justificaciones\n\n");

        try (java.sql.Connection con = java.sql.DriverManager.getConnection(url, "root", "");
             java.sql.PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {

            boolean hayDatos = false;
            while (rs.next()) {
                hayDatos = true;
                sb.append("[").append(rs.getString("fecha")).append("] ")
                  .append(rs.getString("matricula")).append(" - ").append(rs.getString("alumno"))
                  .append(" | ").append(rs.getString("materia"))
                  .append(" -> ").append(rs.getString("estado"));
                String motivo = rs.getString("motivo");
                if (motivo != null && !motivo.isEmpty()) {
                    sb.append(" (").append(motivo).append(")");
                }
                sb.append("\n");
            }

            if (!hayDatos) {
                sb.append("No hay registros de asistenca");
            }

            javax.swing.JTextArea area = new javax.swing.JTextArea(sb.toString(), 14, 52);
            area.setEditable(false);
            JOptionPane.showMessageDialog(this, new javax.swing.JScrollPane(area), "Historial de Asistencias", JOptionPane.INFORMATION_MESSAGE);

        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al consultar historial:\n" + ex.getMessage(), "Error MySQL", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnConsultarHistorialActionPerformed

    private void jMenuItem5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem5ActionPerformed
    CarrerasJD carreras = new CarrerasJD(this, true);
    carreras.setLocationRelativeTo(this);
    carreras.setVisible(true);
    }//GEN-LAST:event_jMenuItem5ActionPerformed

    private void tblClasesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblClasesMouseClicked
    int fila = tblClases.getSelectedRow();
        if (fila == -1) return;

        String numClase = tblClases.getValueAt(fila, 0).toString();
        String materia = tblClases.getValueAt(fila, 1).toString();
        String dias = tblClases.getValueAt(fila, 2).toString();
        String horario = tblClases.getValueAt(fila, 3) + " - " + tblClases.getValueAt(fila, 4);
        String aula = tblClases.getValueAt(fila, 5).toString();

        StringBuilder info = new StringBuilder();
        info.append("Clase #").append(numClase).append(": ").append(materia).append("\n")
            .append("Días: ").append(dias).append(" | Horario: ").append(horario).append("\n")
            .append("Aula: ").append(aula).append("\n\n")
            .append("Registro de Asistencias\n");

        String url = "jdbc:mysql://localhost:3306/controldeasistencia";
        String sql = "SELECT matricula, alumno, estado, motivo FROM asistencias WHERE materia = ?";

        try (java.sql.Connection con = java.sql.DriverManager.getConnection(url, "root", "");
             java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, materia);
            try (java.sql.ResultSet rs = ps.executeQuery()) {
                boolean hayRegistros = false;
                while (rs.next()) {
                    hayRegistros = true;
                    info.append("• ").append(rs.getString("matricula")).append(" - ")
                        .append(rs.getString("alumno")).append(" [").append(rs.getString("estado")).append("]");
                    String motivo = rs.getString("motivo");
                    if (motivo != null && !motivo.isEmpty()) {
                        info.append(" (").append(motivo).append(")");
                    }
                    info.append("\n");
                }
                if (!hayRegistros) {
                    info.append("Sin registros de asistencia para esta materia");
                }
            }

            JOptionPane.showMessageDialog(this, info.toString(), "Detalle de Clase", JOptionPane.INFORMATION_MESSAGE);

        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al ver asistencias:\n" + ex.getMessage(), "Error MySQL", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_tblClasesMouseClicked

    private void cargarTablaClases() {
        javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel(
            new Object[]{"N.Clase", "Nombre Clase", "Fecha", "Hora Inicio", "Hora Fin", "Aula"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        String url = "jdbc:mysql://localhost:3306/controldeasistencia";
        String sql = "SELECT c.id, m.nombre AS materia, c.dias_semana, c.horario, c.numero_aula "
                   + "FROM clases c LEFT JOIN materias m ON c.materia_id = m.id ORDER BY c.id ASC";

        try (java.sql.Connection con = java.sql.DriverManager.getConnection(url, "root", "");
             java.sql.PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String horario = rs.getString("horario");
                String horaInicio = horario;
                String horaFin = "";
                if (horario != null && horario.contains("-")) {
                    String[] partes = horario.split("-");
                    horaInicio = partes[0].trim();
                    horaFin = partes.length > 1 ? partes[1].trim() : "";
                }

                modelo.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("materia"),
                    rs.getString("dias_semana"),
                    horaInicio,
                    horaFin,
                    rs.getString("numero_aula")
                });
            }

            tblClases.setModel(modelo);
            tblClases.setRowHeight(26);

        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar clases:\n" + ex.getMessage(), "Error MySQL", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    
    /**|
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new mian().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem MenuSalir;
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnConsultarHistorial;
    private javax.swing.JButton btnEnviarCorreo;
    private javax.swing.JButton btnJustificarFalta;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenu jMenu5;
    private javax.swing.JMenu jMenu6;
    private javax.swing.JMenu jMenu7;
    private javax.swing.JMenuBar jMenuBar2;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JMenuItem jMenuItem4;
    private javax.swing.JMenuItem jMenuItem5;
    private javax.swing.JMenuItem jMenuItem6;
    private javax.swing.JMenuItem jMenuItem7;
    private javax.swing.JMenuItem jMenuItem8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JRadioButtonMenuItem jRadioButtonMenuItem1;
    private javax.swing.JRadioButtonMenuItem jRadioButtonMenuItem2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JMenuBar mnuCatalogos;
    private javax.swing.JTable tblClases;
    // End of variables declaration//GEN-END:variables
}

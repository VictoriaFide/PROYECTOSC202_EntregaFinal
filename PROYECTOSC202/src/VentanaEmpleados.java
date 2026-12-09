/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
import javax.swing.JOptionPane;
/**
 *
 * @author carla
 */
public class VentanaEmpleados extends javax.swing.JFrame {
    // aqui se guarda el gestor de empleados para usar sus metodos
    private GestorEmpleados gestor;

// constructor que recibe lo que necesita desde el menu principal
    public VentanaEmpleados(GestorEmpleados gestor) {
        initComponents();
        this.gestor = gestor;
        setLocationRelativeTo(null);
// el cuadro blanco solo muestra, no se escribe en el
        txtSalas.setEditable(false);
        txtSalas.setFont(new java.awt.Font("Consolas", java.awt.Font.PLAIN, 15));
// se pintan los botones igual que en el menu
        pintarBoton(btnVer, new java.awt.Color(52, 120, 246));
        pintarBoton(btnReservar, new java.awt.Color(52, 120, 246));
        pintarBoton(btnLiberar, new java.awt.Color(52, 120, 246));
        pintarBoton(btnCapacidad, new java.awt.Color(52, 120, 246));
        pintarBoton(btnAgregar, new java.awt.Color(52, 120, 246));
        pintarBoton(btnEliminar, new java.awt.Color(52, 120, 246));
        pintarBoton(btnVolver, new java.awt.Color(255, 145, 77));
// se acomoda todo centrado
        acomodar(new javax.swing.JButton[]{btnVer, btnReservar, btnLiberar, btnCapacidad, btnAgregar, btnEliminar});
// al abrir la ventana ya se muestra la informacion
        txtSalas.setText(verEmpleados());
    }

// pide un numero con una ventanita, si cancela devuelve -1
    private int leerNumero(String mensaje) {
        String lectura = JOptionPane.showInputDialog(mensaje);
        if (lectura == null) {
            return -1;
        }
        return Integer.parseInt(lectura);
    }
// arma la lista de empleados con todos sus datos
    private String verEmpleados() {
        String resultado = "EMPLEADOS (" + gestor.getCantidad() + ")\n";
        for (int i = 1; i <= gestor.getCantidad(); i++) {
            resultado += "\n" + i + ".\n" + gestor.consultarEmpleado(i) + "\n";
        }
        return resultado;
    }

// pide los datos de un empleado, si cancela devuelve null
    private Empleado leerEmpleado() {
        Empleado empleado = new Empleado();
        empleado.id = JOptionPane.showInputDialog("Digite la identificacion");
        if (empleado.id == null) {
            return null;
        }
        empleado.nombre = JOptionPane.showInputDialog("Digite el nombre");
        if (empleado.nombre == null) {
            return null;
        }
        empleado.puesto = JOptionPane.showInputDialog("Digite el puesto");
        if (empleado.puesto == null) {
            return null;
        }
        return empleado;
    }

// acomoda cada cosa en su lugar exacto, para que siempre se vea igual y centrado
    private void acomodar(javax.swing.JButton botones[]) {
        int ancho = 700;
// se quita el acomodo automatico de NetBeans y se pone cada cosa con su posicion
        jPanel1.setLayout(null);
        jPanel2.setLayout(null);
// barra de arriba con el titulo centrado
        jPanel2.setBounds(0, 0, ancho, 80);
        jLabel2.setBounds(0, 15, ancho, 45);
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
// cuadro blanco en el centro
        jScrollPane2.setBounds(40, 100, ancho - 80, 230);
// los botones van de 3 en 3 (o de 2 en 2 si son 4), centrados
        int porFila = 3;
        if (botones.length == 4) {
            porFila = 2;
        }
        int anchoBoton = 190;
        int altoBoton = 38;
        int espacio = 20;
        int y = 355;
        for (int i = 0; i < botones.length; i = i + porFila) {
            int cantidad = porFila;
            if (botones.length - i < porFila) {
                cantidad = botones.length - i;
            }
            int anchoFila = cantidad * anchoBoton + (cantidad - 1) * espacio;
            int x = (ancho - anchoFila) / 2;
            for (int j = 0; j < cantidad; j++) {
                botones[i + j].setBounds(x + j * (anchoBoton + espacio), y, anchoBoton, altoBoton);
            }
            y = y + altoBoton + 15;
        }
// el boton volver va centrado abajo de todo
        btnVolver.setBounds((ancho - 170) / 2, y + 10, 170, altoBoton);
// se ajusta el tamano de la ventana y se centra en la pantalla
        jPanel1.setPreferredSize(new java.awt.Dimension(ancho, y + altoBoton + 40));
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
    }

    // esto es para pintar un boton con su color y letra blanca
    private void pintarBoton(javax.swing.JButton boton, java.awt.Color color) {
        boton.setBackground(color);
        boton.setForeground(java.awt.Color.WHITE);
        boton.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
// cuando el mouse pasa encima el boton se aclara, y cuando sale vuelve a su color
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                boton.setBackground(color.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                boton.setBackground(color);
            }
        });
    }
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaEmpleados.class.getName());

    /**
     * Creates new form VentanaEmpleados
     */
    public VentanaEmpleados() {
        initComponents();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnVer = new javax.swing.JButton();
        btnReservar = new javax.swing.JButton();
        btnLiberar = new javax.swing.JButton();
        btnCapacidad = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtSalas = new javax.swing.JTextArea();

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(31, 58, 110));

        jPanel2.setBackground(new java.awt.Color(31, 58, 110));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("EMPLEADOS");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(219, 219, 219)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 31, Short.MAX_VALUE)
                .addComponent(jLabel2))
        );

        btnVer.setText("Ver empleados");
        btnVer.addActionListener(this::btnVerActionPerformed);

        btnReservar.setText("Agregar");
        btnReservar.addActionListener(this::btnReservarActionPerformed);

        btnLiberar.setText("Consultar");
        btnLiberar.addActionListener(this::btnLiberarActionPerformed);

        btnCapacidad.setText("Modificar");
        btnCapacidad.addActionListener(this::btnCapacidadActionPerformed);

        btnAgregar.setText("Eliminar");
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        btnEliminar.setText("Buscar por ID");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnVolver.setText("Volver");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        txtSalas.setColumns(20);
        txtSalas.setRows(5);
        jScrollPane2.setViewportView(txtSalas);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(34, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 549, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(btnReservar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnVer, javax.swing.GroupLayout.DEFAULT_SIZE, 160, Short.MAX_VALUE))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(45, 45, 45)
                                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(15, 15, 15))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGap(33, 33, 33)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnLiberar, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnCapacidad, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(27, 27, 27)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnAgregar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnEliminar, javax.swing.GroupLayout.DEFAULT_SIZE, 160, Short.MAX_VALUE))
                        .addGap(36, 36, 36))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVer)
                    .addComponent(btnLiberar)
                    .addComponent(btnAgregar))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnReservar)
                    .addComponent(btnCapacidad)
                    .addComponent(btnEliminar))
                .addGap(31, 31, 31)
                .addComponent(btnVolver)
                .addGap(0, 75, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerActionPerformed
        // muestra la lista de empleados
        txtSalas.setText(verEmpleados());
    }//GEN-LAST:event_btnVerActionPerformed

    private void btnCapacidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCapacidadActionPerformed
        // pide el empleado y sus datos nuevos
        int espacio = leerNumero(verEmpleados() + "\nDigite el numero del empleado");
        if (espacio == -1) {
            return;
        }
        if (!gestor.espacioValido(espacio)) {
            txtSalas.setText(verEmpleados() + "\nEMPLEADO NO ENCONTRADO");
            return;
        }
        Empleado empleado = leerEmpleado();
        if (empleado == null) {
            return;
        }
        gestor.modificarEmpleado(espacio, empleado);
        txtSalas.setText(verEmpleados() + "\nEmpleado modificado correctamente.");
    }//GEN-LAST:event_btnCapacidadActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // busca el nombre con la identificacion
        String id = JOptionPane.showInputDialog("Digite la identificacion del empleado");
        if (id == null) {
            return;
        }
        txtSalas.setText("Identificacion " + id + ": " + gestor.buscarNombrePorID(id));
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnReservarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReservarActionPerformed
        // pide los datos y agrega un empleado nuevo
        Empleado empleado = leerEmpleado();
        if (empleado == null) {
            return;
        }
        gestor.agregarEmpleado(empleado);
        txtSalas.setText(verEmpleados() + "\nEmpleado agregado correctamente.");
    }//GEN-LAST:event_btnReservarActionPerformed

    private void btnLiberarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLiberarActionPerformed
        // muestra todos los datos de un empleado
        int espacio = leerNumero(verEmpleados() + "\nDigite el numero del empleado");
        if (espacio == -1) {
            return;
        }
        txtSalas.setText(gestor.consultarEmpleado(espacio));
    }//GEN-LAST:event_btnLiberarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        // pide el empleado y lo elimina
        int espacio = leerNumero(verEmpleados() + "\nDigite el numero del empleado");
        if (espacio == -1) {
            return;
        }
        if (!gestor.espacioValido(espacio)) {
            txtSalas.setText(verEmpleados() + "\nEMPLEADO NO ENCONTRADO");
            return;
        }
        gestor.eliminarEmpleado(espacio);
        txtSalas.setText(verEmpleados() + "\nEmpleado eliminado correctamente.");
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        // cierra esta ventana y se queda el menu principal
        dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaEmpleados().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnCapacidad;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLiberar;
    private javax.swing.JButton btnReservar;
    private javax.swing.JButton btnVer;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea txtSalas;
    // End of variables declaration//GEN-END:variables
}

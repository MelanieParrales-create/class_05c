package views;

import java.util.*;
import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class frmIdioma extends javax.swing.JInternalFrame {

    private javax.swing.JComboBox cmbIdiomas;
    private javax.swing.JButton cmdSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel panelito;

    String Expre;
    DataOutputStream salida;
    String Direc = System.getProperty("user.dir")+"\\data\\";
    String dir = System.getProperty("user.dir")+"\\dist\\class_05c.jar";

    public frmIdioma(String xp) {
        Expre = xp;
        initComponents();
        cargaCombo();
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        cmbIdiomas = new javax.swing.JComboBox();
        cmdSalir = new javax.swing.JButton();
        panelito = new javax.swing.JPanel();

        setTitle(ResourceBundle.getBundle(Expre).getString("Cambiar"));

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 12));
        jLabel1.setText(ResourceBundle.getBundle(Expre).getString("Lenguaje"));

        cmdSalir.setText(ResourceBundle.getBundle(Expre).getString("Salir"));
        cmdSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdSalirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelitoLayout = new javax.swing.GroupLayout(panelito);
        panelito.setLayout(panelitoLayout);
        panelitoLayout.setHorizontalGroup(
                panelitoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 60, Short.MAX_VALUE)
        );
        panelitoLayout.setVerticalGroup(
                panelitoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 55, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(panelito, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(cmdSalir))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel1)
                                                .addGap(77, 77, 77)
                                                .addComponent(cmbIdiomas, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(36, 36, 36)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1)
                                        .addComponent(cmbIdiomas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(18, 18, 18)
                                                .addComponent(cmdSalir)
                                                .addContainerGap(46, Short.MAX_VALUE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(panelito, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addContainerGap())))
        );

        pack();
    }

    private void cmdSalirActionPerformed(java.awt.event.ActionEvent evt) {
        Escribir();
        this.restartApplication();
    }

    private void cargaCombo(){
        if(Expre.compareTo("resources.misRecursos")==0){
            cmbIdiomas.addItem("Español");
            cmbIdiomas.addItem("Ingles");
        }else{
            cmbIdiomas.addItem("Spanish");
            cmbIdiomas.addItem("English");
        }
    }

    private void Escribir(){
        boolean continua = true;
        try{
            salida = new DataOutputStream(new FileOutputStream(Direc + "Idioma.dat"));
        }catch (IOException err){
            JOptionPane.showMessageDialog(null, "Error. No se pudo abrir el archivo para escritura.\n" + err.toString());
            continua = false;
        }
        if(continua){
            try{
                if(cmbIdiomas.getSelectedIndex()==0)
                    salida.writeChar('E');
                else
                    salida.writeChar('I');
            }catch(IOException err){
                JOptionPane.showMessageDialog(null, "Error. Al escribir sobre el archivo.\n" + err.toString());
            }

            try{
                salida.flush();
                salida.close();
            }catch(IOException err){
                JOptionPane.showMessageDialog(null, "Error. Al tratar de cerrar el archivo.\n" + err.toString());
            }
        }
    }

    public void restartApplication(){
        final String javaBin = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";
        final File currentJar = new File(dir);

        /* is it a jar file? */
        if(!currentJar.getName().endsWith(".jar"))
            return;

        /* Build command: java -jar application.jar */
        final ArrayList<String> command = new ArrayList<String>();
        command.add(javaBin);
        command.add("-jar");
        command.add(currentJar.getPath());

        final ProcessBuilder builder = new ProcessBuilder(command);
        try {
            builder.start();
        } catch (IOException ex) {
            Logger.getLogger(frmPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
        System.exit(0);
    }
}




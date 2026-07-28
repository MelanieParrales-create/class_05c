package views;

import javax.swing.JFrame;
import java.io.*;
import java.util.*;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;

public class frmPrincipal extends javax.swing.JFrame {

    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenu jMenu5;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;

    String Expre = "";
    DataInputStream entrada;
    String Direc = System.getProperty("user.dir")+"\\data\\";

    public frmPrincipal() {
        idioma();
        initComponents();
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void initComponents() {

        jDesktopPane1 = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();
        jMenu3 = new javax.swing.JMenu();
        jMenu4 = new javax.swing.JMenu();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenu5 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jMenu1.setText(ResourceBundle.getBundle(Expre).getString("Mantenimientos"));
        jMenuBar1.add(jMenu1);

        jMenu2.setText(ResourceBundle.getBundle(Expre).getString("Procesos"));
        jMenuBar1.add(jMenu2);

        jMenu3.setText(ResourceBundle.getBundle(Expre).getString("Reportes"));
        jMenuBar1.add(jMenu3);

        jMenu4.setText(ResourceBundle.getBundle(Expre).getString("Utilitarios"));

        jMenuItem2.setText(ResourceBundle.getBundle(Expre).getString("Cambiar"));
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        jMenu4.add(jMenuItem2);

        jMenuBar1.add(jMenu4);

        jMenu5.setText(ResourceBundle.getBundle(Expre).getString("Salir"));

        jMenuItem1.setText(ResourceBundle.getBundle(Expre).getString("Terminar"));
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenu5.add(jMenuItem1);

        jMenuBar1.add(jMenu5);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jDesktopPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 713, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jDesktopPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 279, Short.MAX_VALUE)
        );

        pack();
    }

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {
        salir();
    }

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {
        JInternalFrame formita = new frmIdioma(Expre);
        jDesktopPane1.add(formita);
        formita.setVisible(true);
    }

    private void idioma(){
        switch(Lectura()){
            case 'E':
                this.Expre = "resources.misRecursos";
                break;
            case 'I':
                this.Expre = "resources.myResources";
                break;
            default:
                this.Expre = "resources.misRecursos";
        }
    }

    private void salir(){
        Object opciones[] = {ResourceBundle.getBundle(Expre).getString("Si"),
                ResourceBundle.getBundle(Expre).getString("No")};
        if(JOptionPane.showOptionDialog(rootPane,
                ResourceBundle.getBundle(Expre).getString("menSalir"),
                ResourceBundle.getBundle(Expre).getString("Confirmacion"),
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE,null,opciones,opciones[1]) == JOptionPane.OK_OPTION){
            System.exit(0);
        }
    }

    private char Lectura() {
        boolean continua = true;
        char letra = ' ';
        try{
            entrada = new DataInputStream(new FileInputStream(Direc + "Idioma.dat"));
        }catch (IOException err){
            continua = false;
        }
        if(continua){
            try{
                letra = entrada.readChar();
            }catch (EOFException err){
                continua = false;
            }catch (IOException err){
                JOptionPane.showMessageDialog(null, "Error. No se puede leer el registro.\n" + err.toString());
            }
            try{
                entrada.close();
            }catch (IOException err){
                JOptionPane.showMessageDialog(rootPane, err.getMessage());
            }
        }
        return letra;
    }
}

import views.frmPrincipal;

public class corrida {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                frmPrincipal frm = new frmPrincipal();
                frm.setVisible(true);
            }
        });
    }
}
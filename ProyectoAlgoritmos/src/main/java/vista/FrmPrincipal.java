package vista;
import javax.swing.*;
import controlador.ControladorAtencion;

public class FrmPrincipal extends JFrame {
    private JButton btnRegistrar, btnListar, btnEliminar, btnReportes;
    private ControladorAtencion controlador = new ControladorAtencion();

    public FrmPrincipal(String rol) {
        setTitle("Panel de " + rol.toUpperCase() + " - Tayka TI S.A.C.");
        setSize(450,250);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        btnRegistrar = new JButton("Registrar atención");
        btnRegistrar.setBounds(30,50,160,30);
        btnListar = new JButton("Listar atenciones");
        btnListar.setBounds(220,50,160,30);
        btnEliminar = new JButton("Eliminar atención");
        btnEliminar.setBounds(30,100,160,30);
        btnReportes = new JButton("Reportes");
        btnReportes.setBounds(220,100,160,30);

        add(btnRegistrar); add(btnListar); add(btnEliminar); add(btnReportes);

        // Control de acceso según rol
        if (rol.equals("tecnico")) {
            btnEliminar.setEnabled(false);
            btnReportes.setEnabled(false);
        } else if (rol.equals("soporte")) {
            btnEliminar.setEnabled(false);
            btnListar.setEnabled(false);
            btnReportes.setEnabled(false);
        }

        btnRegistrar.addActionListener(e -> controlador.mostrarLista());
    }
}

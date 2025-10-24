package vista;

import javax.swing.*;
import modelo.Usuario;
import conexionbasededatos.UsuarioBD;

public class FrmLogin extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtClave;
    private JButton btnIngresar, btnRegistrar;

    public FrmLogin() {
        setTitle("Inicio de sesión - Tayka TI S.A.C.");
        setSize(350,250);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(50,50,80,25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(140,50,150,25);
        add(txtUsuario);

        JLabel lblClave = new JLabel("Clave:");
        lblClave.setBounds(50,90,80,25);
        add(lblClave);

        txtClave = new JPasswordField();
        txtClave.setBounds(140,90,150,25);
        add(txtClave);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(50,140,100,30);
        add(btnIngresar);

        btnRegistrar = new JButton("Registrar usuario");
        btnRegistrar.setBounds(170,140,150,30);
        add(btnRegistrar);

        btnIngresar.addActionListener(e -> login());
        btnRegistrar.addActionListener(e -> new FrmRegistrarUsuario().setVisible(true));
    }

    private void login() {
        String usuario = txtUsuario.getText();
        String clave = new String(txtClave.getPassword());
        Usuario u = UsuarioBD.validarAcceso(usuario, clave);

        if (u != null) {
            JOptionPane.showMessageDialog(this, "Bienvenido, " + u.getNombre());

            switch (u.getRol().toLowerCase()) {
                case "admin":
                    new FrmPrincipalAdmin().setVisible(true);
                    break;

                case "tecnico":
                    new FrmPrincipalTecnico(u.getNombre()).setVisible(true);
                    break;

                case "soporte":
                    new FrmPrincipalSoporte(u.getNombre()).setVisible(true);
                    break;

                default:
                    JOptionPane.showMessageDialog(this, "Rol no reconocido.");
                    return;
            }

            dispose(); // cerrar el login
        }
    }

    public static void main(String[] args) {
        new FrmLogin().setVisible(true);
    }
}

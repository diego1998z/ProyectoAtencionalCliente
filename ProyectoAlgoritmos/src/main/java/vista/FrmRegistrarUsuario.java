package vista;

import javax.swing.*;
import modelo.Usuario;
import conexionbasededatos.UsuarioBD;

public class FrmRegistrarUsuario extends JFrame {
    private JTextField txtNombre, txtUsuario, txtClave;
    private JComboBox<String> cbRol;
    private JButton btnRegistrar;

    public FrmRegistrarUsuario() {
        setTitle("Registrar nuevo usuario");
        setSize(350,300);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(50,30,80,25);
        add(lblNombre);
        txtNombre = new JTextField();
        txtNombre.setBounds(140,30,150,25);
        add(txtNombre);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(50,70,80,25);
        add(lblUsuario);
        txtUsuario = new JTextField();
        txtUsuario.setBounds(140,70,150,25);
        add(txtUsuario);

        JLabel lblClave = new JLabel("Clave:");
        lblClave.setBounds(50,110,80,25);
        add(lblClave);
        txtClave = new JTextField();
        txtClave.setBounds(140,110,150,25);
        add(txtClave);

        JLabel lblRol = new JLabel("Rol:");
        lblRol.setBounds(50,150,80,25);
        add(lblRol);
        cbRol = new JComboBox<>(new String[]{"admin", "tecnico", "soporte"});
        cbRol.setBounds(140,150,150,25);
        add(cbRol);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(110,200,120,30);
        add(btnRegistrar);

        btnRegistrar.addActionListener(e -> registrar());
    }

    private void registrar() {
        Usuario u = new Usuario(0,
                txtNombre.getText(),
                txtUsuario.getText(),
                txtClave.getText(),
                cbRol.getSelectedItem().toString());

        if (UsuarioBD.registrarUsuario(u)) {
            JOptionPane.showMessageDialog(this, "Usuario registrado correctamente");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar usuario");
        }
    }
}

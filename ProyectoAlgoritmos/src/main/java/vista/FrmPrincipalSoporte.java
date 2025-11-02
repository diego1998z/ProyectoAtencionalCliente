package vista;

import javax.swing.*;
import controlador.ControladorAtencion;
import modelo.Atencion;
import modelo.Cliente;

public class FrmPrincipalSoporte extends JFrame {
    private JButton btnRegistrar;
    private ControladorAtencion controlador;
    private String nombreSoporte;

    public FrmPrincipalSoporte(String nombreSoporte) {
        this.nombreSoporte = nombreSoporte;
        controlador = new ControladorAtencion();

        setTitle("Panel Soporte - " + nombreSoporte);
        setSize(400, 400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setBounds(50, 40, 100, 25);
        add(lblCliente);
        JTextField txtCliente = new JTextField();
        txtCliente.setBounds(150, 40, 180, 25);
        add(txtCliente);

        JLabel lblTecnico = new JLabel("Técnico:");
        lblTecnico.setBounds(50, 80, 100, 25);
        add(lblTecnico);
        JTextField txtTecnico = new JTextField();
        txtTecnico.setBounds(150, 80, 180, 25);
        add(txtTecnico);

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(50, 120, 100, 25);
        add(lblTipo);
        JComboBox<String> cbTipo = new JComboBox<>(new String[]{"Hardware", "Red", "Software"});
        cbTipo.setBounds(150, 120, 180, 25);
        add(cbTipo);

        JLabel lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setBounds(50, 160, 100, 25);
        add(lblDescripcion);
        JTextArea txtDescripcion = new JTextArea();
        JScrollPane scroll = new JScrollPane(txtDescripcion);
        scroll.setBounds(150, 160, 180, 80);
        add(scroll);

        JLabel lblFecha = new JLabel("Fecha:");
        lblFecha.setBounds(50, 260, 100, 25);
        add(lblFecha);
        JTextField txtFecha = new JTextField("YYYY-MM-DD");
        txtFecha.setBounds(150, 260, 180, 25);
        add(txtFecha);

        btnRegistrar = new JButton("Registrar atención");
        btnRegistrar.setBounds(120, 310, 160, 30);
        add(btnRegistrar);

        btnRegistrar.addActionListener(e -> {
            String nombreCliente = txtCliente.getText();
            String tecnico = txtTecnico.getText();
            String tipo = cbTipo.getSelectedItem().toString();
            String descripcion = txtDescripcion.getText();
            String fecha = txtFecha.getText();

            if (nombreCliente.isEmpty() || tecnico.isEmpty() || descripcion.isEmpty() || fecha.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos obligatorios.");
                return;
            }

            // ✅ Crear el objeto Cliente
            Cliente cliente = new Cliente(0, nombreCliente, "", "", "");

            // ✅ Crear la atención con cliente como objeto
            Atencion a = new Atencion(0, cliente, tecnico, tipo, descripcion, fecha, "Pendiente");

            controlador.registrarAtencion(a);
            JOptionPane.showMessageDialog(this, "Atención registrada correctamente.");

            // Limpiar campos
            txtCliente.setText("");
            txtTecnico.setText("");
            txtDescripcion.setText("");
            txtFecha.setText("");
        });
    }
}

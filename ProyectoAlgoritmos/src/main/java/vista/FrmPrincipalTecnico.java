package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import controlador.ControladorAtencion;
import modelo.Atencion;
import java.util.List;

public class FrmPrincipalTecnico extends JFrame {
    private JButton btnRegistrar, btnPendientes, btnAtender;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private ControladorAtencion controlador;
    private String nombreTecnico;

    public FrmPrincipalTecnico(String nombreTecnico) {
        this.nombreTecnico = nombreTecnico;
        controlador = new ControladorAtencion();

        setTitle("Panel Técnico - " + nombreTecnico);
        setSize(800, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ===== BOTONES =====
        btnRegistrar = new JButton("Registrar nueva atención");
        btnRegistrar.setBounds(30, 20, 200, 30);
        add(btnRegistrar);

        btnPendientes = new JButton("Ver mis pendientes");
        btnPendientes.setBounds(250, 20, 180, 30);
        add(btnPendientes);

        btnAtender = new JButton("Marcar como atendida");
        btnAtender.setBounds(450, 20, 180, 30);
        add(btnAtender);

        // ===== TABLA =====
        modeloTabla = new DefaultTableModel();
        modeloTabla.setColumnIdentifiers(new String[]{"ID", "Cliente", "Técnico", "Tipo", "Descripción", "Fecha", "Estado"});
        tabla = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(30, 70, 740, 350);
        add(scroll);

        // ===== EVENTOS =====
        btnRegistrar.addActionListener(e -> registrarAtencion());
        btnPendientes.addActionListener(e -> cargarPendientes());
        btnAtender.addActionListener(e -> marcarAtendida());

        // Cargar pendientes al iniciar
        cargarPendientes();
    }

    // Registrar nueva atención (solo las suyas)
    private void registrarAtencion() {
        String cliente = JOptionPane.showInputDialog("Nombre del cliente:");
        String tipo = JOptionPane.showInputDialog("Tipo (Hardware, Red, Software):");
        String descripcion = JOptionPane.showInputDialog("Descripción del problema:");
        String fecha = JOptionPane.showInputDialog("Fecha (YYYY-MM-DD):");

        if (cliente == null) return;

        Atencion a = new Atencion(0, cliente, nombreTecnico, tipo, descripcion, fecha, "Pendiente");
        controlador.registrarAtencion(a);
        JOptionPane.showMessageDialog(this, "Atención registrada correctamente.");
        cargarPendientes();
    }

    // Cargar solo las atenciones del técnico logueado
    private void cargarPendientes() {
        modeloTabla.setRowCount(0);
        List<Atencion> lista = controlador.listarDesdeBD();
        for (Atencion a : lista) {
            if (a.getTecnico().equalsIgnoreCase(nombreTecnico)) {
                modeloTabla.addRow(new Object[]{
                        a.getId(), a.getCliente(), a.getTecnico(),
                        a.getTipo(), a.getDescripcion(), a.getFecha(), a.getEstado()
                });
            }
        }
    }

    // Marcar atención como atendida
    private void marcarAtendida() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una atención para marcar como atendida.");
            return;
        }

        int id = (int) modeloTabla.getValueAt(fila, 0);
        controlador.actualizarEstadoAtencion(id, "Atendida");
        JOptionPane.showMessageDialog(this, "Atención marcada como atendida.");
        cargarPendientes();
    }
}

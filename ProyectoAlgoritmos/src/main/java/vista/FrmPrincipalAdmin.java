package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import controlador.ControladorAtencion;
import modelo.Atencion;
import modelo.Cliente;
import java.awt.event.*;
import java.util.List;

public class FrmPrincipalAdmin extends JFrame {
    private JButton btnRegistrar, btnListar, btnEliminar, btnOrdenar, btnReporte;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private ControladorAtencion controlador;

    public FrmPrincipalAdmin() {
        controlador = new ControladorAtencion();

        setTitle("Panel Administrador - Tayka TI S.A.C.");
        setSize(900, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ===== BOTONES =====
        btnRegistrar = new JButton("Registrar atención");
        btnRegistrar.setBounds(30, 20, 160, 30);
        add(btnRegistrar);

        btnListar = new JButton("Listar atenciones");
        btnListar.setBounds(200, 20, 160, 30);
        add(btnListar);

        btnEliminar = new JButton("Eliminar atención");
        btnEliminar.setBounds(370, 20, 160, 30);
        add(btnEliminar);

        btnOrdenar = new JButton("Ordenar / Buscar");
        btnOrdenar.setBounds(540, 20, 160, 30);
        add(btnOrdenar);

        btnReporte = new JButton("Generar reporte");
        btnReporte.setBounds(710, 20, 160, 30);
        add(btnReporte);

        // ===== TABLA =====
        modeloTabla = new DefaultTableModel();
        modeloTabla.setColumnIdentifiers(new String[]{"ID", "Cliente", "Técnico", "Tipo", "Descripción", "Fecha", "Estado"});
        tabla = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(30, 70, 830, 350);
        add(scroll);

        // ===== EVENTOS =====
        btnRegistrar.addActionListener(e -> registrarAtencion());
        btnListar.addActionListener(e -> cargarTabla());
        btnEliminar.addActionListener(e -> eliminarAtencion());
        btnOrdenar.addActionListener(e -> ordenarPorCliente());
        btnReporte.addActionListener(e -> generarReporte());

        cargarTabla(); // carga inicial
    }

    // ====== FUNCIONES ======

    // Registrar nueva atención
    private void registrarAtencion() {
        String nombreCliente = JOptionPane.showInputDialog("Nombre del cliente:");
        String tecnico = JOptionPane.showInputDialog("Nombre del técnico:");
        String tipo = JOptionPane.showInputDialog("Tipo (Hardware, Red, Software):");
        String descripcion = JOptionPane.showInputDialog("Descripción del problema:");
        String fecha = JOptionPane.showInputDialog("Fecha (YYYY-MM-DD):");

        if (nombreCliente == null || tecnico == null || tipo == null) return;

        // ✅ Crear objeto Cliente (aunque sea con datos mínimos)
        Cliente cliente = new Cliente(0, nombreCliente, "", "", "");

        // ✅ Crear objeto Atencion con cliente como objeto
        Atencion a = new Atencion(0, cliente, tecnico, tipo, descripcion, fecha, "Pendiente");

        controlador.registrarAtencion(a);
        JOptionPane.showMessageDialog(this, "Atención registrada correctamente.");
        cargarTabla();
    }

    // Mostrar todos los registros desde la base de datos
    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        List<Atencion> lista = controlador.listarDesdeBD();
        for (Atencion a : lista) {
            modeloTabla.addRow(new Object[]{
                    a.getId(),
                    a.getCliente() != null ? a.getCliente().getNombre() : "Sin cliente",
                    a.getTecnico(),
                    a.getTipo(),
                    a.getDescripcion(),
                    a.getFecha(),
                    a.getEstado()
            });
        }
    }

    // Eliminar registro seleccionado
    private void eliminarAtencion() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una atención para eliminar.");
            return;
        }
        int id = (int) modeloTabla.getValueAt(fila, 0);
        controlador.eliminarAtencion(id);
        JOptionPane.showMessageDialog(this, "Atención eliminada correctamente.");
        cargarTabla();
    }

    // Ordenar por cliente
    private void ordenarPorCliente() {
        String filtro = JOptionPane.showInputDialog("Ingrese parte del nombre del cliente:");
        List<Atencion> lista = controlador.listarDesdeBD();

        if (filtro != null && !filtro.isEmpty()) {
            lista.removeIf(a -> a.getCliente() == null || !a.getCliente().getNombre().toLowerCase().contains(filtro.toLowerCase()));
        }

        lista.sort((a1, a2) -> {
            if (a1.getCliente() == null || a2.getCliente() == null) return 0;
            return a1.getCliente().getNombre().compareToIgnoreCase(a2.getCliente().getNombre());
        });

        modeloTabla.setRowCount(0);
        for (Atencion a : lista) {
            modeloTabla.addRow(new Object[]{
                    a.getId(),
                    a.getCliente() != null ? a.getCliente().getNombre() : "Sin cliente",
                    a.getTecnico(),
                    a.getTipo(),
                    a.getDescripcion(),
                    a.getFecha(),
                    a.getEstado()
            });
        }
    }

    // Generar reporte simple
    private void generarReporte() {
        JOptionPane.showMessageDialog(this, "📊 Reporte generado correctamente (simulado).");
    }

    public static void main(String[] args) {
        new FrmPrincipalAdmin().setVisible(true);
    }
}

package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import controlador.ControladorAtencion;
import modelo.Atencion;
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
        setSize(800, 500);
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
        modeloTabla.setColumnIdentifiers(new String[]{"ID", "Cliente", "Técnico", "Tipo", "Descripción", "Fecha"});
        tabla = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(30, 70, 740, 350);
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

    // Registrar nueva atención (simulada)
    private void registrarAtencion() {
        String cliente = JOptionPane.showInputDialog("Nombre del cliente:");
        String tecnico = JOptionPane.showInputDialog("Nombre del técnico:");
        String tipo = JOptionPane.showInputDialog("Tipo (Hardware, Red, Software):");
        String descripcion = JOptionPane.showInputDialog("Descripción del problema:");
        String fecha = JOptionPane.showInputDialog("Fecha (YYYY-MM-DD):");

        if (cliente == null || tecnico == null) return;

        Atencion a = new Atencion(0, cliente, tecnico, tipo, descripcion, fecha);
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
                    a.getId(), a.getCliente(), a.getTecnico(),
                    a.getTipo(), a.getDescripcion(), a.getFecha()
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
            lista.removeIf(a -> !a.getCliente().toLowerCase().contains(filtro.toLowerCase()));
        }

        lista.sort((a1, a2) -> a1.getCliente().compareToIgnoreCase(a2.getCliente()));

        modeloTabla.setRowCount(0);
        for (Atencion a : lista) {
            modeloTabla.addRow(new Object[]{
                    a.getId(), a.getCliente(), a.getTecnico(),
                    a.getTipo(), a.getDescripcion(), a.getFecha(), a.getEstado()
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

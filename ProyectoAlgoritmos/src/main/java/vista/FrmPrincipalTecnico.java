package vista;

import controlador.ControladorAtencion;
import modelo.Atencion;
import modelo.Tecnico;
import conexionbasededatos.AtencionBD;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FrmPrincipalTecnico extends JFrame {

    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private ControladorAtencion controlador;
    private Tecnico tecnicoActual;

    public FrmPrincipalTecnico(Tecnico tecnico) {
        this.tecnicoActual = tecnico;
        this.controlador = new ControladorAtencion();

        setTitle("Panel del Técnico - " + tecnicoActual.getNombre());
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        // --- Título ---
        JLabel lblTitulo = new JLabel("Gestión de Atenciones del Técnico", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(lblTitulo, BorderLayout.NORTH);

        // --- Tabla ---
        String[] columnas = {"ID", "Cliente", "Técnico", "Tipo", "Descripción", "Fecha", "Estado"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tabla);
        panel.add(scrollPane, BorderLayout.CENTER);

        // --- Botones ---
        JPanel panelBotones = new JPanel();

        JButton btnRegistrar = new JButton("Registrar nueva atención");
        JButton btnMarcarAtendida = new JButton("Marcar como atendida");
        JButton btnActualizar = new JButton("Actualizar lista");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnMarcarAtendida);
        panelBotones.add(btnActualizar);

        panel.add(panelBotones, BorderLayout.SOUTH);

        add(panel);

        // --- Eventos de botones ---
        btnMarcarAtendida.addActionListener(e -> marcarComoAtendida());
        btnActualizar.addActionListener(e -> cargarTabla());

        // --- Cargar datos al iniciar ---
        cargarTabla();
    }

    // ✅ Método para cargar las atenciones del técnico actual
    private void cargarTabla() {
        modeloTabla.setRowCount(0); // Limpia la tabla
        List<Atencion> lista = controlador.listarPorTecnico(tecnicoActual.getNombre());
        for (Atencion a : lista) {
            Object[] fila = {
                    a.getId(),
                    a.getCliente(),
                    a.getTecnico(),
                    a.getTipo(),
                    a.getDescripcion(),
                    a.getFecha(),
                    a.getEstado()
            };
            modeloTabla.addRow(fila);
        }
    }

    // ✅ Método para marcar una atención como atendida
    private void marcarComoAtendida() {
        int filaSeleccionada = tabla.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una atención primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idAtencion = (int) modeloTabla.getValueAt(filaSeleccionada, 0);

        int confirmar = JOptionPane.showConfirmDialog(this, "¿Marcar esta atención como atendida?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            controlador.actualizarEstadoAtencion(idAtencion, "Atendida");
            JOptionPane.showMessageDialog(this, "Atención actualizada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            cargarTabla(); // 🔄 Refresca los datos
        }
    }
}


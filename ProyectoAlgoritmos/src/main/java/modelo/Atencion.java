package modelo;

/**
 * Clase que representa una atención registrada en el sistema Tayka TI S.A.C.
 * Aplica los conceptos de Tipos Abstractos de Datos (TAD),
 * relaciones entre clases (Cliente–Atención–Técnico),
 * y encapsulamiento, vistos en el curso de Algoritmos y Estructuras de Datos.
 */
public class Atencion {
    private int id;
    private Cliente cliente;      // Relación directa con la clase Cliente
    private String tecnico;
    private String tipo;
    private String descripcion;
    private String fecha;
    private String estado;

    // --- Constructores ---
    public Atencion() {
    }

    // Constructor completo
    public Atencion(int id, Cliente cliente, String tecnico, String tipo, String descripcion, String fecha, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.tecnico = tecnico;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estado = estado;
    }

    // Constructor sin estado (por defecto "Pendiente")
    public Atencion(int id, Cliente cliente, String tecnico, String tipo, String descripcion, String fecha) {
        this(id, cliente, tecnico, tipo, descripcion, fecha, "Pendiente");
    }

    // --- Getters y Setters ---
    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getTecnico() {
        return tecnico;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setTecnico(String tecnico) {
        this.tecnico = tecnico;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // --- Representación textual ---
    @Override
    public String toString() {
        return "[" + id + "] " +
                (cliente != null ? cliente.getNombre() : "Cliente no asignado") +
                " - " + tipo + " (" + estado + ")";
    }
}

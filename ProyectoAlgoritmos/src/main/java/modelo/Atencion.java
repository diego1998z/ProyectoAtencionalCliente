package modelo;

public class Atencion {
    private int id;
    private String cliente;
    private String tecnico;
    private String tipo;
    private String descripcion;
    private String fecha;
    private String estado;

    // Constructor con estado
    public Atencion(int id, String cliente, String tecnico, String tipo, String descripcion, String fecha, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.tecnico = tecnico;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estado = estado;
    }

    // Constructor sin estado (compatibilidad con versiones anteriores)
    public Atencion(int id, String cliente, String tecnico, String tipo, String descripcion, String fecha) {
        this(id, cliente, tecnico, tipo, descripcion, fecha, "Pendiente");
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getCliente() { return cliente; }
    public String getTecnico() { return tecnico; }
    public String getTipo() { return tipo; }
    public String getDescripcion() { return descripcion; }
    public String getFecha() { return fecha; }
    public String getEstado() { return estado; }

    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "[" + id + "] " + cliente + " - " + tipo + " (" + estado + ")";
    }
}

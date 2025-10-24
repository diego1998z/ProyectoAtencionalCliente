package modelo;

public class Atencion {
    private int id;
    private String cliente;
    private String tecnico;
    private String tipo;
    private String descripcion;
    private String fecha;

    public Atencion(int id, String cliente, String tecnico, String tipo, String descripcion, String fecha) {
        this.id = id;
        this.cliente = cliente;
        this.tecnico = tecnico;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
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

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return id + " - " + cliente + " - " + tipo + " - " + fecha;
    }
}

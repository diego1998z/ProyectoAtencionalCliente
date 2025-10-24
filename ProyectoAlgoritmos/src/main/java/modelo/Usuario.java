package modelo;

public class Usuario {
    private int id;
    private String nombre;
    private String usuario;
    private String clave;
    private String rol;

    public Usuario(int id, String nombre, String usuario, String clave, String rol) {
        this.id = id;
        this.nombre = nombre;
        this.usuario = usuario;
        this.clave = clave;
        this.rol = rol;
    }

    // Getters (métodos para obtener los valores)
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getUsuario() { return usuario; }
    public String getClave() { return clave; }
    public String getRol() { return rol; }

    // Setters (métodos para modificar los valores)
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public void setClave(String clave) { this.clave = clave; }
    public void setRol(String rol) { this.rol = rol; }

    @Override
    public String toString() {
        return id + " | " + nombre + " | " + usuario + " | " + rol;
    }
}

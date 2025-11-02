package modelo;

/**
 * Clase que representa a un Cliente dentro del sistema Tayka TI S.A.C.
 * Forma parte del modelo de datos (Tipo Abstracto de Dato - TAD),
 * aplicada al curso de Algoritmos y Estructuras de Datos.
 */
public class Cliente {

    // --- Atributos ---
    private int id;
    private String nombre;
    private String correo;
    private String telefono;
    private String empresa; // opcional: para empresas o clientes corporativos

    // --- Constructores ---
    public Cliente() {
    }

    public Cliente(int id, String nombre, String correo, String telefono, String empresa) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.empresa = empresa;
    }

    // --- Métodos Getters ---
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmpresa() {
        return empresa;
    }

    // --- Métodos Setters ---
    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
    public int compareToIgnoreCase(Cliente otro) {
        if (otro == null) return 0;
        return this.nombre.compareToIgnoreCase(otro.nombre);
    }
    // --- Método toString ---
    @Override
    public String toString() {
        return nombre + " (" + correo + ")";
    }
}

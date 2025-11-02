package modelo;

public class  Tecnico extends Usuario {

    private String especialidad;

    public Tecnico(int id, String nombre, String usuario, String clave, String rol, String especialidad) {
        // Llamamos al constructor de Usuario con los 5 parámetros correctos
        super(id, nombre, usuario, clave, rol);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    // ✅ Usado por FrmPrincipalTecnico
    public String getNombre() {
        return super.getNombre();
    }
}


package Modelo;

public class DatosSesion {
    private Usuario usuario;

    public DatosSesion(Usuario usuario) {
        this.usuario = usuario;
    }

    public void agregarTarea(Tarea tarea) {
        usuario.agregarTarea(tarea);
    }

    public Usuario getUsuario() {
        return usuario;
    }
}

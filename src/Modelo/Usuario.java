package Modelo;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nombre;
    private String clave;
    private List<Tarea> tareas;

    public Usuario(String nombre, String clave) {
        this.nombre = nombre;
        this.clave = clave;
        this.tareas = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getClave() { return clave; }
    public List<Tarea> getTareas() { return tareas; }

    public void agregarTarea(Tarea tarea) {
        tareas.add(tarea);
    }
}

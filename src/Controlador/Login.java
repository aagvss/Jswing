package Controlador;

import Modelo.DatosLogin;
import Modelo.Usuario;

public class Login {
    public Usuario autenticar(String usuario, String clave, DatosLogin datosLogin) {
        // Simulación: devuelve usuario si coincide
        for (Usuario u : datosLogin.getUsuarios()) {
            if (u.getNombre().equals(usuario) && u.getClave().equals(clave)) {
                return u;
            }
        }
        return null;
    }
}

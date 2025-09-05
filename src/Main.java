import Modelo.Usuario;
import Vista.MainView;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("agustin","1234");
        MainView menu = new MainView(usuario);
        menu.setVisible(true);
    }
}

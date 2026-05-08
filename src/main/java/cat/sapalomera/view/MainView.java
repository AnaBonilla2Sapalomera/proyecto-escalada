package cat.sapalomera.view;

import org.jline.terminal.Terminal;

import java.util.List;

public class MainView extends AbstractView {

    public MainView(Terminal terminal) {
        super(terminal);
    }

    public String showMainMenu() {
        return showMenu("Selecciona una opción:", List.of(
                new MenuItem("manage_schools", "Gestión de escuelas"),
                new MenuItem("manage_climbers", "Gestión de escaladores"),
                new MenuItem("search_menu", "Búsqueda global"),
                new MenuItem("exit", "Salir")
        ));
    }
}

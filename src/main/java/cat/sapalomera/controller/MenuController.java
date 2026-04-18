package cat.sapalomera.controller;

import cat.sapalomera.view.MenuView;
import org.jdbi.v3.core.Jdbi;
import org.jline.terminal.Terminal;

public class MenuController {
    private final Jdbi jdbi;
    private final Terminal terminal;
    private final MenuView view;

    public MenuController(Jdbi jdbi, Terminal terminal) {
        this.jdbi = jdbi;
        this.terminal = terminal;
        this.view = new MenuView(terminal);
    }

    public void showMainMenu() {
        var option = view.showMainMenu();

        terminal.writer().println("Selected option: " + option);
        terminal.writer().flush();
    }
}

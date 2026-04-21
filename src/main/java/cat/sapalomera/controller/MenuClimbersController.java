package cat.sapalomera.controller;

import cat.sapalomera.view.MenuSchoolsView;
import org.jdbi.v3.core.Jdbi;
import org.jline.terminal.Terminal;

public class MenuClimbersController {
    private final MenuSchoolsView view;

    public MenuClimbersController(Jdbi jdbi, Terminal terminal) {
        this.view = new MenuSchoolsView(terminal);
    }

    public void showSubMenu() {
        var option = view.showSubMenu();

        if (option.equals("back")) {
            return;
        }
        System.out.println("todo");
    }
}

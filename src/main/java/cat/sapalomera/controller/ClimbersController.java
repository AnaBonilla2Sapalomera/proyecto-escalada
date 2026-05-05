package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.view.ClimbersView;
import cat.sapalomera.view.FormUtils;
import org.jline.reader.LineReaderBuilder;
import org.jline.reader.UserInterruptException;
import org.jline.terminal.Terminal;

public class ClimbersController {
    private final AppContext context;
    private final Terminal terminal;
    private final ClimbersView view;

    public ClimbersController(AppContext context, Terminal terminal) {
        this.context = context;
        this.terminal = terminal;
        this.view = new ClimbersView(terminal);
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSubMenu();

            switch (option) {
                case "create" -> {
                    try {
                        var climber = view.showCreateClimberForm();
                        context.climberDao.save(climber);
                    } catch (UserInterruptException e) {
                        FormUtils.showMessage(terminal, "Formulario cancelado.");
                    }
                }
                case "modify", "delete" -> System.out.println("No implementado aaaun!");
                case "search" -> {
                    var reader = LineReaderBuilder.builder().terminal(terminal).build();
                    var query = FormUtils.askStringRequired(reader, "Introduce el término de búsqueda: ");
                    var climbers = context.climberDao.search(query);
                    view.listClimbers(climbers);
                }
                case "list" -> {
                    var climbers = context.climberDao.findAll();
                    view.listClimbers(climbers);
                }
                case "back" -> exit = true;
            }
        }
    }
}

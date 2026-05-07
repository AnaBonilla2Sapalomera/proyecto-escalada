package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.model.entity.Climber;
import cat.sapalomera.util.FormUtils;
import cat.sapalomera.view.ClimbersView;

public class ClimberManagerController {
    private final AppContext context;
    private final ClimbersView view;
    private final Climber climber;

    public ClimberManagerController(AppContext context, Climber climber) {
        this.context = context;
        this.view = new ClimbersView(context.getTerminal());
        this.climber = climber;
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showClimberSubMenu(climber);

            switch (option) {
                case "modify" -> System.out.println("No implementado aaaun!");
                case "delete" -> {
                    var confirmation = FormUtils.askYesNo(context.getTerminal(),
                            "Estás seguro de querer eliminar este escalador?");
                    if (!confirmation) {
                        break;
                    }

                    context.climberDao.delete(climber);
                    exit = true;
                }
                case "back" -> exit = true;
            }
        }
    }
}

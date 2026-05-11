package cat.sapalomera.escalada.controller;

import cat.sapalomera.escalada.config.AppContext;
import cat.sapalomera.escalada.model.entity.Climber;
import cat.sapalomera.escalada.util.RouteUtils;
import cat.sapalomera.escalada.view.ClimbersView;
import org.jline.reader.UserInterruptException;

import java.util.List;

public class ClimberManagerController {
    private final AppContext context;
    private final ClimbersView view;
    private Climber climber;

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
                case "show_data" -> view.listClimbers(List.of(climber));
                case "set_max_route" -> {
                    var allRoutes = context.routeDao.findAll();
                    view.selectRoute(allRoutes).ifPresent(route -> {
                        climber.setMaxRouteId(route.getId());
                        context.climberDao.update(climber);
                    });
                }
                case "find_peers" -> {
                    if (climber.getMaxRouteId() == null) {
                        view.notMaxRouteDefined();
                        break;
                    }

                    var maxRoute = context.routeDao.findById(climber.getMaxRouteId()).orElseThrow();

                    var difficultyVal = RouteUtils.difficultyNumericValue(maxRoute.getDifficulty());
                    var peers = context.climberDao.findClimbersByMaxDifficulty(difficultyVal);

                    view.listClimbers(peers);
                }
                case "modify" -> {
                    try {
                        climber = view.showModifyClimberForm(climber);
                        context.climberDao.update(climber);
                    } catch (UserInterruptException e) {
                        view.showFormCancelledMessage();
                    }
                }
                case "delete" -> {
                    var routes = context.routeDao.findAllByCreator(climber.getId());
                    var hasRoutes = !routes.isEmpty();

                    if (hasRoutes) {
                        view.showRoutesWarning(routes);
                    }

                    var confirmation = view.askDeleteConfirmation(hasRoutes);
                    if (!confirmation) {
                        break;
                    }

                    routes.forEach(context.routeDao::delete);
                    context.climberDao.delete(climber);

                    exit = true;
                }
                case "back" -> exit = true;
            }
        }
    }
}

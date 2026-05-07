package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.util.FormUtils;
import cat.sapalomera.view.SchoolsView;
import org.jline.reader.UserInterruptException;

public class SchoolsController {
    private final AppContext context;
    private final SchoolsView view;

    public SchoolsController(AppContext context) {
        this.context = context;
        this.view = new SchoolsView(context.getTerminal());
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSubMenu();

            switch (option) {
                case "create" -> {
                    try {
                        var school = view.showCreateSchoolForm();
                        context.schoolDao.save(school);
                    } catch (UserInterruptException e) {
                        FormUtils.showMessage(context.getTerminal(), "Formulario cancelado.");
                    }
                }
                case "select" -> {
                    var schools = context.schoolDao.findAll();
                    view.selectSchool(schools)
                            .ifPresent(school -> new SchoolManagerController(context, school).showSubMenu());
                }
                case "list" -> {
                    var schools = context.schoolDao.findAll();
                    view.listSchools(schools);
                }
                case "back" -> exit = true;
            }
        }
    }
}

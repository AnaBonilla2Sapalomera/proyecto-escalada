package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.view.FormUtils;
import cat.sapalomera.view.SchoolsView;
import org.jline.reader.LineReaderBuilder;
import org.jline.reader.UserInterruptException;
import org.jline.terminal.Terminal;

public class SchoolsController {
    private final AppContext context;
    private final Terminal terminal;
    private final SchoolsView view;

    public SchoolsController(AppContext context, Terminal terminal) {
        this.context = context;
        this.terminal = terminal;
        this.view = new SchoolsView(terminal);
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
                        FormUtils.showMessage(terminal, "Formulario cancelado.");
                    }
                }
                case "manage_sectors" -> {
                    var schools = context.schoolDao.findAll();
                    view.selectSchool(schools)
                            .ifPresent(school -> new SectorsController(context, terminal, school).showSubMenu());
                }
                case "modify", "delete" -> System.out.println("No implementado aaaun!");
                case "search" -> {
                    var reader = LineReaderBuilder.builder().terminal(terminal).build();
                    var query = FormUtils.askStringRequired(reader, "Introduce el término de búsqueda: ");
                    var schools = context.schoolDao.search(query);
                    view.listSchools(schools);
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

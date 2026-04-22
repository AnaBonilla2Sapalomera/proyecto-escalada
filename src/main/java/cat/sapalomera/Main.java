package cat.sapalomera;

import cat.sapalomera.controller.MainController;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.locator.ClasspathSqlLocator;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        var jdbi = Jdbi.create("jdbc:h2:./data/escalada");

        jdbi.useHandle(handle -> {
            var initSql = ClasspathSqlLocator.create().getResource("init-db.sql");
            handle.execute(initSql);
        });

        try (var terminal = TerminalBuilder.builder().system(true).build()) {
            var context = new AppContext(jdbi);
            var controller = new MainController(context, terminal);
            controller.showMainMenu();
        }
    }
}

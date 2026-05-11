package cat.sapalomera.escalada;

import cat.sapalomera.escalada.config.AppContext;
import cat.sapalomera.escalada.config.H2DataSource;
import cat.sapalomera.escalada.controller.MainController;
import org.jdbi.v3.core.Jdbi;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        var jdbi = H2DataSource.getJdbi();

        try {
            seedIfNeeded(args);
            runApp(jdbi);
        } finally {
            H2DataSource.close();
        }
    }

    private static void seedIfNeeded(String[] args) {
        if (List.of(args).contains("--seed")) {
            H2DataSource.seedDb();
        }
    }

    private static void runApp(Jdbi jdbi) throws IOException {
        try (var terminal = TerminalBuilder.builder().system(true).build()) {
            var context = new AppContext(jdbi, terminal);
            var controller = new MainController(context);
            controller.showMainMenu();
        }
    }
}

package cat.sapalomera;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.config.H2DataSource;
import cat.sapalomera.controller.MainController;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        var jdbi = H2DataSource.getJdbi();

        try (var terminal = TerminalBuilder.builder().system(true).build()) {
            var context = new AppContext(jdbi);
            var controller = new MainController(context, terminal);
            controller.showMainMenu();
        }

        H2DataSource.close();
    }
}

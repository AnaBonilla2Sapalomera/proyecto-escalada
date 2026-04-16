package cat.sapalomera;

import org.jdbi.v3.core.Jdbi;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws IOException {
        var jdbi = Jdbi.create("jdbc:h2:./data/escalada");

        jdbi.useHandle(handle -> {
            try (var databaseInitSqlStream = Main.class.getResourceAsStream("/init-db.sql")) {
                if (databaseInitSqlStream == null) {
                    throw new RuntimeException("Unable to load init SQL file");
                }
                var databaseInitSql = new String(databaseInitSqlStream.readAllBytes(), StandardCharsets.UTF_8);

                handle.createQuery(databaseInitSql);
            }
        });

        try (var terminal = TerminalBuilder.builder().system(true).build()) {
            var reader = LineReaderBuilder.builder().terminal(terminal).build();

            while (true) {
                var line = reader.readLine("prompt> ");

                if (line.equals("exit")) {
                    break;
                }

                terminal.writer().println("You entered: " + line);
                terminal.flush();
            }

            terminal.writer().println("Goodbye!");
        }
    }
}

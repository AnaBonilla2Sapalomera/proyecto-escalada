package cat.sapalomera;

import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try (var connection = DriverManager.getConnection("jdbc:h2:./data/escalada")) {
            try (var databaseInitSqlStream = Main.class.getResourceAsStream("/init-db.sql"); var statement = connection.createStatement()) {
                if (databaseInitSqlStream == null) {
                    throw new RuntimeException("Unable to load init SQL file");
                }
                var databaseInitSql = new String(databaseInitSqlStream.readAllBytes(), StandardCharsets.UTF_8);
                statement.executeUpdate(databaseInitSql);
            }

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
        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
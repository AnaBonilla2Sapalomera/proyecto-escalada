package cat.sapalomera;

import cat.sapalomera.controller.MainController;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.locator.ClasspathSqlLocator;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args)  {
        var jdbi = H2DataSource.getConnection();

        boolean success = jdbi.withHandle(handle -> {
            try {
                var initSql = ClasspathSqlLocator.create().getResource("init-db.sql");
                handle.execute(initSql);
                handle.createQuery("SELECT 1 FROM CLIMBERS LIMIT 1").mapTo(Integer.class).findFirst();
                handle.createQuery("SELECT 1 FROM ROUTES LIMIT 1").mapTo(Integer.class).findFirst();
                handle.createQuery("SELECT 1 FROM SECTORS LIMIT 1").mapTo(Integer.class).findFirst();
                handle.createQuery("SELECT 1 FROM SCHOOLS LIMIT 1").mapTo(Integer.class).findFirst();
                handle.createQuery("SELECT 1 FROM ROUTE_SECTIONS LIMIT 1").mapTo(Integer.class).findFirst();
                handle.createQuery("SELECT 1 FROM SECTOR_RESTRICTIONS LIMIT 1").mapTo(Integer.class).findFirst();
                return true;
            } catch (Exception e) {
                System.err.println("Fallo al inicializar tablas: " + e.getMessage());
                return false;
            }
        });

        if (success) {
            System.out.println("Base de datos inicializada correctamente ");
        } else {
            System.out.println("Error con la inicializacion de la base de datos");
            return;
        }

            try (var terminal = TerminalBuilder.builder().system(true).build()) {

                var context = new AppContext(jdbi);
                var controller = new MainController(context, terminal);
                controller.showMainMenu();

            } catch (Exception e) {
                System.out.println("Error durante la ejecucion" + e.getMessage());
            }

    }
}

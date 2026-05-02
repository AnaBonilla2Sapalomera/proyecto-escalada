package cat.sapalomera;

<<<<<<< Updated upstream
import cat.sapalomera.controller.MainController;
=======
import cat.sapalomera.views.Vista;
import org.jdbi.v3.core.Jdbi;
>>>>>>> Stashed changes
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        var jdbi = H2DataSource.getJdbi();

        try (var terminal = TerminalBuilder.builder().system(true).build()) {
<<<<<<< Updated upstream
            var context = new AppContext(jdbi);
            var controller = new MainController(context, terminal);
            controller.showMainMenu();
        }

        H2DataSource.close();
=======
//            var reader = LineReaderBuilder.builder().terminal(terminal).build();

// LLAMADA CORRECTA: Usando la variable 'vista' (el objeto), no la clase 'Vista'
//            int seleccion = vista.mostrarMenuYObtenerSeleccion();

            vista = new Vista(terminal);

            arrancarApp();
        }


    }


    public static void arrancarApp() {
        try {
            boolean salir = false;
            while (!salir) {
                // Llamamos al menú de la vista que devuelve la opción elegida
                int opcion = vista.mostrarMenuYObtenerSeleccion();

                switch (opcion) {
                    case 0 -> nuevaEscalada();
                    case 1 -> verHistorial();
                    case 2 -> verEstadisticas();
                    case 3 -> salir = true;
                }
            }

            vista.mostrarMensajeDespedida();

        } catch (IOException e) {
            System.err.println("Error en la ejecución: " + e.getMessage());
        }
    }

    private static void nuevaEscalada() {
        // Aquí usarías el Jdbi para insertar datos
        vista.imprimirMensaje("Iniciando registro de nueva escalada...");
        // handle.execute("INSERT INTO...");
    }

    private static void verHistorial() {
        vista.imprimirMensaje("Mostrando historial de la base de datos...");
    }

    private static void verEstadisticas() {
        vista.imprimirMensaje("Calculando estadísticas...");
>>>>>>> Stashed changes
    }
}

package cat.sapalomera.views;

import org.jline.terminal.Attributes;
import org.jline.terminal.Terminal;
import org.jline.utils.InfoCmp.Capability;
import java.io.IOException;

public class Vista {
    // 1. ELIMINADOS LOS 'static'
    private Terminal terminal;
    private final String[] opciones = {"Nueva Escalada", "Ver Historial", "Estadísticas", "Salir"};
    private int seleccionado = 0;

    public Vista(Terminal terminal) {
        this.terminal = terminal; // Aquí se asigna cuando haces 'new Vista(terminal)'
    }

    public int mostrarMenuYObtenerSeleccion() throws IOException {
        Attributes originalAttributes = terminal.enterRawMode();

        // Todo: mejorar la secuencia cuando el usuario introduce una opcion y luego accede a la opcion del menu

        // Todo: Si pones s dos veces se traba en la segunda opcion

        try {
            while (true) {
                renderizarMenu();


                // Leemos el código de la tecla
                int c = terminal.reader().read();

                // CASO A: Secuencias de escape (Flechas del teclado)
                if (c == 27) {
                    int p1 = terminal.reader().read();
                    int p2 = terminal.reader().read();
                    if (p1 == 91) {
                        if (p2 == 65) moverArriba();    // Flecha Arriba
                        else if (p2 == 66) moverAbajo(); // Flecha Abajo
                    }
                }
                // CASO B: Teclas alternativas (W para arriba, S para abajo)
                else if (c == 'w' || c == 'W') {
                    moverArriba();
                }
                else if (c == 's' || c == 'S') {
                    moverAbajo();
                }
                // CASO C: Confirmar selección (Enter)
                else if (c == 13 || c == 10) {
                    return seleccionado;
                }
            }
        } finally {
            terminal.setAttributes(originalAttributes);
        }
    }

    // Métodos auxiliares para no repetir código
    private void moverArriba() {
        seleccionado = (seleccionado > 0) ? seleccionado - 1 : opciones.length - 1;
    }

    private void moverAbajo() {
        seleccionado = (seleccionado < opciones.length - 1) ? seleccionado + 1 : 0;
    }

    // 3. ELIMINADO EL 'static'
    private void renderizarMenu() {
        terminal.puts(Capability.clear_screen);
        terminal.writer().println("=== GESTOR DE ESCALADA ===");
        for (int i = 0; i < opciones.length; i++) {
            if (i == seleccionado) {
                terminal.writer().println("\u001B[32m > " + opciones[i] + " <\u001B[0m");
            } else {
                terminal.writer().println("   " + opciones[i]);
            }
        }
        terminal.flush();
    }

    public void imprimirMensaje(String msg) {
        terminal.writer().println(msg);
        terminal.writer().println("Presiona Enter para continuar...");
        terminal.flush();
        try { terminal.reader().read(); } catch (IOException ignored) {}
    }

    public void mostrarMensajeDespedida() {
        terminal.writer().println("¡Adiós!");
        terminal.flush();
    }


}
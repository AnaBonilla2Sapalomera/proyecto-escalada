package cat.sapalomera.view;

import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;
import org.jline.utils.InfoCmp;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;

public class FormUtils {
    private static final String QUESTION_MARK = new AttributedStringBuilder()
            .style(AttributedStyle.DEFAULT.foreground(AttributedStyle.GREEN))
            .append('?')
            .toAnsi();

    private static final String CROSS_MARK = new AttributedStringBuilder()
            .style(AttributedStyle.DEFAULT.foreground(AttributedStyle.RED).bold())
            .append("✘")
            .toAnsi();

    public static String askString(LineReader reader, String message) {
        var msgPrompt = new AttributedStringBuilder()
                .style(AttributedStyle.DEFAULT.foreground(AttributedStyle.BLUE).bold())
                .append(message)
                .toAnsi();

        return reader.readLine(QUESTION_MARK + ' ' + msgPrompt);
    }

    public static void showError(String message) {
        var msgPrompt = new AttributedStringBuilder()
                .style(AttributedStyle.DEFAULT.foreground(AttributedStyle.RED).bold())
                .append(message)
                .toAnsi();

        System.out.println(msgPrompt);;
    }

    public static void showMessage(String message) {
        var msgPrompt = new AttributedStringBuilder()
                .style(AttributedStyle.DEFAULT.foreground(AttributedStyle.BLUE).bold())
                .append(message)
                .toAnsi();

        System.out.println(msgPrompt);;
    }

    public static LocalDate askDate(LineReader reader, String message) {
        while (true) {
            try {
                var result = askString(reader, message);
                return LocalDate.parse(result);
            } catch (DateTimeException e) {
                reader.printAbove(
                        CROSS_MARK + " Fecha inválida. Inténtalo de nuevo (formato: YYYY-MM-DD)."
                );
            }
        }
    }

    public static int askInteger(LineReader reader, String message) {
        while (true) {
            try {
                var result = askString(reader, message);
                return Integer.parseInt(result);
            } catch (NumberFormatException e) {
                reader.printAbove(
                        CROSS_MARK + " Número inválido. Inténtalo de nuevo."
                );
            }
        }
    }

    public static double askDouble(LineReader reader, String message) {
        while (true) {
            try {
                var result = askString(reader, message).replace(",", ".");
                return Double.parseDouble(result);
            } catch (NumberFormatException e) {
                reader.printAbove(
                        CROSS_MARK + " Número inválido. Inténtalo de nuevo."
                );
            }
        }
    }

    public static String askOptions(Terminal terminal, String message, Map<String, String> options) {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        final var keyName = "default";

        var listPromptBuilder = builder.createListPrompt()
                .name(keyName)
                .message(message);

        options.entrySet().stream()
                .sorted(Map.Entry.comparingByKey(Comparator.reverseOrder()))
                .forEachOrdered(e ->
                        listPromptBuilder.newItem(e.getKey()).text(e.getValue()).add());

        listPromptBuilder.addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());

            // mover cursor arriba
            terminal.puts(InfoCmp.Capability.cursor_up);

            return result.get(keyName).getDisplayResult();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}

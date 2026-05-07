package cat.sapalomera.utils;

import org.jline.prompt.ConfirmResult;
import org.jline.prompt.ListResult;
import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReader;
import org.jline.terminal.Terminal;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;
import org.jline.utils.InfoCmp;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.*;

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
                .style(AttributedStyle.DEFAULT.bold())
                .append(message)
                .toAnsi();

        return reader.readLine(QUESTION_MARK + ' ' + msgPrompt);
    }

    public static String askStringRequired(LineReader reader, String message) {
        while (true) {
            var str = askString(reader, message);
            if (str.isBlank()) {
                reader.printAbove(CROSS_MARK + " Este campo es obligatorio.");
            } else {
                return str;
            }
        }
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

    public static int askUnsignedInt(LineReader reader, String message, int minInclusive) {
        while (true) {
            try {
                var result = Integer.parseUnsignedInt(askString(reader, message));
                if (result >= minInclusive) {
                    return result;
                }


                reader.printAbove(
                        CROSS_MARK + " El valor debe ser mayor o igual a " + minInclusive + "."
                );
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

    public static String askWithValidator(LineReader reader, InputValidator validator, String message) {
        while (true) {
            var result = askString(reader, message);
            if (validator.isValid(result)) {
                return result;
            }

            reader.printAbove(
                    CROSS_MARK + " " + validator.getNotValidMessage()
            );
        }
    }

    public static <T> T askListOptions(Terminal terminal, String message, List<T> options) {
        var optionMap = new LinkedHashMap<T, String>();
        for (var opt : options) {
            optionMap.put(opt, opt.toString());
        }

        return askOptions(terminal, message, optionMap);
    }

    public static <T> T askOptions(Terminal terminal, String message, Map<T, String> options) {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        final var keyName = "default";

        var listPromptBuilder = builder.createListPrompt()
                .name(keyName)
                .message(message);

        var idToKey = new HashMap<String, T>();

        for (var entry : options.entrySet()) {
            var id = entry.getKey().toString();
            idToKey.put(id, entry.getKey());
            listPromptBuilder.newItem(id).text(entry.getValue()).add();
        }

        listPromptBuilder.addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());

            // mover cursor arriba
            terminal.puts(InfoCmp.Capability.cursor_up);

            var listValue = (ListResult) result.get(keyName);
            return idToKey.get(listValue.getSelectedId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean askYesNo(Terminal terminal, String message) {
            var prompter = PrompterFactory.create(terminal);
            var builder = prompter.newBuilder();

            final var keyName = "default";

            builder.createConfirmPrompt()
                    .name(keyName)
                    .message(message)
            .addPrompt();

            try {
                var result = prompter.prompt(Collections.emptyList(), builder.build());

                // mover cursor arriba
                terminal.puts(InfoCmp.Capability.cursor_up);

                var confirmValue = (ConfirmResult) result.get(keyName);
                return confirmValue.isConfirmed();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
    }

    public static void showMessage(Terminal terminal, String message) {
        var msgPrompt = new AttributedStringBuilder()
                .style(AttributedStyle.DEFAULT.foreground(AttributedStyle.BLUE).bold())
                .append(message)
                .toAnsi();

        terminal.writer().println(msgPrompt);
        terminal.flush();
    }
}

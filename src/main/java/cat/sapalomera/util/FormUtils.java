package cat.sapalomera.util;

import org.jetbrains.annotations.Nullable;
import org.jline.prompt.ConfirmResult;
import org.jline.prompt.ListResult;
import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;
import org.jline.utils.InfoCmp;

import java.text.NumberFormat;
import java.text.ParseException;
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

    private final Terminal terminal;
    private final LineReader reader;

    public FormUtils(Terminal terminal) {
        this.terminal = terminal;
        this.reader = LineReaderBuilder.builder().terminal(terminal).build();
    }

    public String askString(String message) {
        var msgPrompt = new AttributedStringBuilder()
                .style(AttributedStyle.DEFAULT.bold())
                .append(message)
                .toAnsi();

        return reader.readLine(QUESTION_MARK + ' ' + msgPrompt);
    }

    public String askStringOrDefault(String message, String defaultValue) {
        var str = askString(message + " [" + defaultValue + "] ");
        return str.isBlank() ? defaultValue : str;
    }


    public double askDoubleOrDefault(String message, double defaultValue) {
        var dbl = askDouble(message + " [" + defaultValue + "] ", true);

        return dbl == 0.0 ? defaultValue : dbl;
    }

    public String askWithValidatorOrDefault(InputValidator validator, String message, String defaultValue) {
        while (true) {
            var result = askString(message + " [" + defaultValue + "] ");

            if (result.isBlank()) {
                return defaultValue;
            }

            if (validator.isValid(result)) {
                return result;
            }


            reader.printAbove(
                    CROSS_MARK + " " + validator.getNotValidMessage()
            );
        }
    }

    public LocalDate askDateOrDefault(String message, LocalDate defaultValue) {
        return askDateOrDefault(message, defaultValue, false);
    }

    public LocalDate askDateOrDefault(String message, LocalDate defaultValue, boolean allowEmpty) {
        while (true) {
            try {

                String defaultStr = (defaultValue == null) ? "No asignada" : defaultValue.toString();
                String m = message + " [" + defaultStr + "] ";

                String result = askString(m);

                if (result.isBlank()) {
                    if (allowEmpty) {
                        return defaultValue;
                    }
                    reader.printAbove(CROSS_MARK + " La fecha no puede estar vacía. (formato: YYYY-MM-DD)");
                    continue;
                }

                return LocalDate.parse(result);
            } catch (DateTimeException e) {
                reader.printAbove(
                        CROSS_MARK + " Fecha inválida. Inténtalo de nuevo (formato: YYYY-MM-DD)."
                );
            }
        }
    }

    public int askPositiveIntOrDefault(String message, int defaultValue) {
        var value = askPositiveInt(message + " [" + defaultValue + "] ", true);

        return value == 0 ? defaultValue : value;
    }

    public String askStringRequired(String message) {
        while (true) {
            var str = askString(message);
            if (str.isBlank()) {
                reader.printAbove(CROSS_MARK + " Este campo es obligatorio.");
            } else {
                return str;
            }
        }
    }

    public LocalDate askDate(String message) {
        while (true) {
            try {
                var result = askString(message);
                return LocalDate.parse(result);
            } catch (DateTimeException e) {
                reader.printAbove(
                        CROSS_MARK + " Fecha inválida. Inténtalo de nuevo (formato: YYYY-MM-DD)."
                );
            }
        }
    }

    public int askPositiveInt(String message) {
        return askPositiveInt(message, false);
    }
    public int askPositiveInt(String message, boolean allowEmpty) {
        while (true) {
            try {
                var input = askString(message);
                if (allowEmpty && input.isBlank()) {
                    return 0;
                }

                var result = Integer.parseInt(input);

                if (result <= 0) {
                    reader.printAbove(
                            CROSS_MARK + " El valor debe ser positivo."
                    );
                    continue;
                }

                return result;
            } catch (NumberFormatException e) {
                reader.printAbove(
                        CROSS_MARK + " Número inválido. Inténtalo de nuevo."
                );
            }
        }
    }

    public double askDouble(String message) {
        return askDouble(message, false);
    }

    public double askDouble(String message, boolean allowEmpty) {
        var format = NumberFormat.getInstance(Locale.getDefault());

        while (true) {
            try {
                var input = askString(message);

                if (input.isBlank() && allowEmpty) {
                    return 0.0;
                }

                return format.parse(input).doubleValue();
            } catch (ParseException e) {
                reader.printAbove(
                        CROSS_MARK + " Número inválido. Inténtalo de nuevo."
                );
            }
        }
    }

    public double askDoubleWithRange(
            String message,
            @Nullable Double minInclusive,
            @Nullable Double maxInclusive) {
        if (minInclusive != null && maxInclusive != null && minInclusive > maxInclusive) {
            throw new IllegalArgumentException(
                    "minInclusive no puede ser mayor que maxInclusive"
            );
        }

        var format = NumberFormat.getInstance(Locale.getDefault());

        while (true) {
            try {
                var input = askString(message);
                var value = format.parse(input).doubleValue();

                if (minInclusive != null && value < minInclusive) {
                    reader.printAbove(
                            CROSS_MARK + " El número debe ser mayor o igual a " + minInclusive
                    );
                    continue;
                }

                if (maxInclusive != null && value > maxInclusive) {
                    reader.printAbove(
                            CROSS_MARK + " El número debe ser menor o igual a " + maxInclusive
                    );
                    continue;
                }

                return value;
            } catch (ParseException e) {
                reader.printAbove(
                        CROSS_MARK + " Número inválido. Inténtalo de nuevo."
                );
            }
        }
    }


    public String askWithValidator(InputValidator validator, String message) {
        while (true) {
            var result = askString(message);
            if (validator.isValid(result)) {
                return result;
            }

            reader.printAbove(
                    CROSS_MARK + " " + validator.getNotValidMessage()
            );
        }
    }

    public <T> T askListOptions(String message, List<T> options) {
        var optionMap = new LinkedHashMap<T, String>();
        for (var opt : options) {
            optionMap.put(opt, opt.toString());
        }

        return askOptions(message, optionMap);
    }

    public <T> T askOptions(String message, Map<T, String> options) {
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

    public boolean askYesNo(String message) {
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

    public void showMessage(String message) {
        var msgPrompt = new AttributedStringBuilder()
                .style(AttributedStyle.DEFAULT.foreground(AttributedStyle.BLUE).bold())
                .append(message)
                .toAnsi();

        terminal.writer().println(msgPrompt);
        terminal.flush();
    }
}

package cat.sapalomera.util;

import org.jetbrains.annotations.NotNullByDefault;
import org.jetbrains.annotations.Nullable;
import org.jline.terminal.Terminal;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

@NotNullByDefault
public class ConsoleTable {
    private final Terminal terminal;

    public ConsoleTable(Terminal terminal) {
        this.terminal = terminal;
    }

    @SafeVarargs
    public final <T> void printTable(String[] headers, List<T> items, Function<T, @Nullable Object>... columns) {
        var rows = items.stream()
                .map(item -> Arrays.stream(columns)
                        .map(column -> column.apply(item))
                        .toList())
                .toList();

        printTable(headers, rows);
    }

    private void printTable(String[] headers, List<List<@Nullable Object>> rows) {
        var widths = new int[headers.length];

        for (var i = 0; i < headers.length; i++) {
            widths[i] = headers[i].length();
        }

        for (var row : rows) {
            for (var i = 0; i < headers.length; i++) {
                var value = i < row.size() ? String.valueOf(row.get(i)) : "";
                widths[i] = Math.max(widths[i], value.length());
            }
        }

        printSeparator(widths);
        printRow(headers, widths);
        printSeparator(widths);

        for (var row : rows) {
            var values = new String[headers.length];

            for (var i = 0; i < headers.length; i++) {
                values[i] = i < row.size() ? String.valueOf(row.get(i)) : "";
            }

            printRow(values, widths);
        }

        printSeparator(widths);
        terminal.flush();
    }

    private void printSeparator(int[] widths) {
        var writer = terminal.writer();

        writer.print("+");
        for (var width : widths) {
            writer.print("-".repeat(width + 2));
            writer.print("+");
        }
        writer.println();
    }

    private void printRow(String[] values, int[] widths) {
        var writer = terminal.writer();

        writer.print("|");
        for (var i = 0; i < values.length; i++) {
            writer.print(" ");
            writer.print(String.format("%-" + widths[i] + "s", values[i]));
            writer.print(" |");
        }
        writer.println();
    }
}

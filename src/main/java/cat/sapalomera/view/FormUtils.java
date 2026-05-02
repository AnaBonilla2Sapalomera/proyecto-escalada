package cat.sapalomera.view;

import org.jline.reader.LineReader;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;

import java.time.DateTimeException;
import java.time.LocalDate;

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
}

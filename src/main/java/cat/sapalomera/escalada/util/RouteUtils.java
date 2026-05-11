package cat.sapalomera.escalada.util;

import java.util.regex.Pattern;

public class RouteUtils {
    public static final Pattern difficultyPattern = Pattern.compile("^(\\d)([abc]?)(\\+?)$");

    public static int difficultyNumericValue(String difficulty) {
        var matcher = difficultyPattern.matcher(difficulty);
        if (!matcher.matches()) {
            return -1;
        }

        var grade = Integer.parseInt(matcher.group(1));
        var subgrade = matcher.group(2);
        var plus = matcher.group(3);

        var subgradeValue = switch (subgrade) {
            case "a" -> 2;
            case "b" -> 4;
            case "c" -> 6;
            default -> 0;
        };

        if (!plus.isEmpty()) {
            subgradeValue += 1;
        }

        return grade * 10 + subgradeValue;
    }
}

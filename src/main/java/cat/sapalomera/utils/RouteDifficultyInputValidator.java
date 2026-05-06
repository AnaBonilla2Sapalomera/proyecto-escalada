package cat.sapalomera.utils;

import java.util.regex.Pattern;

public class RouteDifficultyInputValidator implements InputValidator {
    private final Pattern pattern = Pattern.compile("^(\\d)([abc]?)(\\+?)$");
    private final String routeType;

    public RouteDifficultyInputValidator(String routeType) {
        this.routeType = routeType;
    }

    public boolean isValid(String value) {
        var matcher = pattern.matcher(value);
        if (!matcher.find()) {
            return false;
        }

        System.out.println(matcher.group(1) + " " + matcher.group(2) + " " + matcher.group(3));

        var grade = Integer.parseUnsignedInt(matcher.group(1));

        // regla común: mínimo 4
        if (grade < 4) {
            return false;
        }

        var isIce = routeType.equals("ice");

        // máximos según tipo
        var maxGrade = isIce ? 8 : 9;
        if (grade > maxGrade) {
            return false;
        }

        // reglas específicas para hielo: el grado máximo es 8b
        if (isIce && grade == 8) {
            // bloquear 8c y 8c+
            var subgrade = matcher.group(2);
            if (subgrade.equals("c")) {
                return false;
            }

            // bloquear 8b+
            var plus = matcher.group(3);
            if (subgrade.equals("b") && !plus.isEmpty()) {
                return false;
            }
        }

        return true;
    }

    public String getNotValidMessage() {
        return "La dificultad no coincide con un formato valido (ej. 5c+, 6a, 6a+, 6b, 6b+).";
    }
}

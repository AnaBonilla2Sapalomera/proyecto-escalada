package cat.sapalomera.escalada.util;

public class RouteDifficultyInputValidator implements InputValidator {
    private final boolean isIceRoute;

    public RouteDifficultyInputValidator(boolean isIceRoute) {
        this.isIceRoute = isIceRoute;
    }

    public boolean isValid(String value) {
        var matcher = RouteUtils.difficultyPattern.matcher(value);
        if (!matcher.matches()) {
            return false;
        }

        var grade = Integer.parseInt(matcher.group(1));

        // regla común: mínimo 4
        if (grade < 4) {
            return false;
        }

        // máximos según tipo
        var maxGrade = isIceRoute ? 8 : 9;
        if (grade > maxGrade) {
            return false;
        }

        // reglas específicas para hielo: el grado máximo es 8b
        if (isIceRoute && grade == 8) {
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

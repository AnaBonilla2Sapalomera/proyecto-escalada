package cat.sapalomera.util;

import cat.sapalomera.model.enums.RouteType;
import org.jetbrains.annotations.NotNullByDefault;

import java.util.regex.Pattern;

@NotNullByDefault
public class RouteDifficultyInputValidator implements InputValidator {
    private final Pattern pattern = Pattern.compile("^(\\d)([abc]?)(\\+?)$");
    private final RouteType routeType;

    public RouteDifficultyInputValidator(RouteType routeType) {
        this.routeType = routeType;
    }

    public boolean isValid(String value) {
        var matcher = pattern.matcher(value);
        if (!matcher.matches()) {
            return false;
        }

        var grade = Integer.parseInt(matcher.group(1));

        // regla común: mínimo 4
        if (grade < 4) {
            return false;
        }

        var isIce = routeType == RouteType.ICE;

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

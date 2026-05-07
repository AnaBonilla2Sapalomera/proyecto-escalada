package cat.sapalomera.util;

import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public interface InputValidator {
    boolean isValid(String value);

    String getNotValidMessage();
}

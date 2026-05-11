package cat.sapalomera.util;

public interface InputValidator {
    boolean isValid(String value);

    String getNotValidMessage();
}

package cat.sapalomera.utils;

public interface InputValidator {
    boolean isValid(String value);

    String getNotValidMessage();
}

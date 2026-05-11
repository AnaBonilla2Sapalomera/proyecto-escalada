package cat.sapalomera.escalada.util;

public interface InputValidator {
    boolean isValid(String value);

    String getNotValidMessage();
}

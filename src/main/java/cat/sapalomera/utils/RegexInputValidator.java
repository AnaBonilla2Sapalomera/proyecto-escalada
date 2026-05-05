package cat.sapalomera.utils;

import java.util.regex.Pattern;

public class RegexInputValidator {
    private final Pattern pattern;
    private final String notValidMessage;

    public RegexInputValidator(Pattern pattern, String notValidMessage) {
        this.pattern = pattern;
        this.notValidMessage = notValidMessage;
    }

    public boolean isValid(String value) {
        return pattern.matcher(value).matches();
    }

    public String getNotValidMessage() {
        return notValidMessage;
    }
}

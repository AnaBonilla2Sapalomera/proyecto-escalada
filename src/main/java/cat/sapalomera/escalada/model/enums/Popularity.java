package cat.sapalomera.escalada.model.enums;

import org.jdbi.v3.core.enums.EnumByOrdinal;

@EnumByOrdinal
public enum Popularity {
    LOW("Baja"),
    MEDIUM("Media"),
    HIGH("Alta");

    private final String description;

    Popularity(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}

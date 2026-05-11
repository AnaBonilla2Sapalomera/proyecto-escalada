package cat.sapalomera.escalada.model.enums;

public enum CardinalDirection {
    NORTH("Norte"),
    SOUTH("Sur"),
    EAST("Este"),
    WEST("Oeste"),
    NORTHEAST("Noreste"),
    NORTHWEST("Noroeste"),
    SOUTHEAST("Sudeste"),
    SOUTHWEST("Sudoeste");

    private final String description;

    CardinalDirection(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}
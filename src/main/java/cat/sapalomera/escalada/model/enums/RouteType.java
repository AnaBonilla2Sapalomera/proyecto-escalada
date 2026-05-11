package cat.sapalomera.escalada.model.enums;

public enum RouteType {
    SPORT("Deportiva"),
    TRAD("Clásica"),
    ICE("Hielo");

    private final String description;

    RouteType(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}

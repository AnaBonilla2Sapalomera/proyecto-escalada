package cat.sapalomera.escalada.model.enums;

public enum RouteStatus {
    SUITABLE("Apta"),
    CONSTRUCTION("Construcción"),
    ENCLOSED("Cerrada");

    private final String description;

    RouteStatus(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}

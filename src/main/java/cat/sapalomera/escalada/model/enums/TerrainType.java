package cat.sapalomera.escalada.model.enums;

public enum TerrainType {
    ROCK("Roca (Clásica/Deportiva)"),
    ICE("Hielo (Gel)");

    private final String description;

    TerrainType(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}

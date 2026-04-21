package cat.sapalomera.models;


public class Sector {
    private final String name;
    private final double latitude;
    private final double longitude;
    private final String accessInstructions;
    private final int popularity;
    private final String terrainType;
    private final long schoolId;

    public Sector(String name, double latitude, double longitude, String accessInstructions,
                  int popularity, String terrainType, long schoolId) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.accessInstructions = accessInstructions;
        this.popularity = popularity;
        this.terrainType = terrainType;
        this.schoolId = schoolId;
    }

    @Override
    public String toString() {
        return "Sector{" +
                "name='" + name + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", accessInstructions='" + accessInstructions + '\'' +
                ", popularity=" + popularity +
                ", terrainType='" + terrainType + '\'' +
                ", schoolId=" + schoolId +
                '}';
    }
}

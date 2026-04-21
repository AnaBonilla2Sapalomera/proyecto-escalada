package cat.sapalomera.models;


public class Sector {
    private final long id;
    private final String name;
    private final double latitude;
    private final double longitude;
    private final String accessInstructions;
    private final int popularity;
    private final String terrainType;
    private final long schoolId;

    public Sector(long id, String name, double latitude, double longitude, String accessInstructions,
                  int popularity, String terrainType, long schoolId) {
        this.id = id;
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.accessInstructions = accessInstructions;
        this.popularity = popularity;
        this.terrainType = terrainType;
        this.schoolId = schoolId;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getAccessInstructions() {
        return accessInstructions;
    }

    public int getPopularity() {
        return popularity;
    }

    public String getTerrainType() {
        return terrainType;
    }

    public long getSchoolId() {
        return schoolId;
    }

    @Override
    public String toString() {
        return "Sector{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", accessInstructions='" + accessInstructions + '\'' +
                ", popularity=" + popularity +
                ", terrainType='" + terrainType + '\'' +
                ", schoolId=" + schoolId +
                '}';
    }
}

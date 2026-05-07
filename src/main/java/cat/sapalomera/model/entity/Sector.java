package cat.sapalomera.model.entity;

import cat.sapalomera.model.enums.Popularity;
import cat.sapalomera.model.enums.TerrainType;

@SuppressWarnings("unused")
public class Sector {
    private long id;
    private String name;
    private double latitude;
    private double longitude;
    private String accessInstructions;
    private Popularity popularity;
    private TerrainType terrainType;
    private long schoolId;

    public Sector() {
    }

    public Sector(long id, String name, double latitude, double longitude, String accessInstructions,
                  Popularity popularity, TerrainType terrainType, long schoolId) {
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

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getAccessInstructions() {
        return accessInstructions;
    }

    public void setAccessInstructions(String accessInstructions) {
        this.accessInstructions = accessInstructions;
    }

    public Popularity getPopularity() {
        return popularity;
    }

    public void setPopularity(Popularity popularity) {
        this.popularity = popularity;
    }

    public TerrainType getTerrainType() {
        return terrainType;
    }

    public void setTerrainType(TerrainType terrainType) {
        this.terrainType = terrainType;
    }

    public long getSchoolId() {
        return schoolId;
    }

    public void setSchoolId(long schoolId) {
        this.schoolId = schoolId;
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

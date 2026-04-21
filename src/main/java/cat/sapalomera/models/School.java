package cat.sapalomera.models;

public class School {
    private final long id;
    private final String name;
    private final String location;
    private final String accessInstructions;
    private final int popularity;

    public School(long id, String name, String location, String accessInstructions, int popularity) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.accessInstructions = accessInstructions;
        this.popularity = popularity;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getAccessInstructions() {
        return accessInstructions;
    }

    public int getPopularity() {
        return popularity;
    }

    @Override
    public String toString() {
        return "School{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", accessInstructions='" + accessInstructions + '\'' +
                ", popularity=" + popularity +
                '}';
    }
}

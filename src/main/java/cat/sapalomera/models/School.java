package cat.sapalomera.models;

@SuppressWarnings("unused")
public class School {
    private long id;
    private String name;
    private String location;
    private String accessInstructions;
    private int popularity;

    public School() {
    }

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

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getAccessInstructions() {
        return accessInstructions;
    }

    public void setAccessInstructions(String accessInstructions) {
        this.accessInstructions = accessInstructions;
    }

    public int getPopularity() {
        return popularity;
    }

    public void setPopularity(int popularity) {
        this.popularity = popularity;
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

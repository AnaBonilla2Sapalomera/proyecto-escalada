package cat.sapalomera.models;

public class School {
    private long id;
    private String name;
    private String location;
    private String accessInstructions;
    private int popularity;

    public School(long id, String name, String location, String accessInstructions, int popularity) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.accessInstructions = accessInstructions;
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

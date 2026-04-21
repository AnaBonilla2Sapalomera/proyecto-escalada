package cat.sapalomera.models;

public class School {
    private final String name;
    private final String location;
    private final String accessInstructions;
    private final int popularity;

    public School(String name, String location, String accessInstructions, int popularity) {
        this.name = name;
        this.location = location;
        this.accessInstructions = accessInstructions;
        this.popularity = popularity;
    }

    @Override
    public String toString() {
        return "School{" +
                "name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", accessInstructions='" + accessInstructions + '\'' +
                ", popularity=" + popularity +
                '}';
    }
}

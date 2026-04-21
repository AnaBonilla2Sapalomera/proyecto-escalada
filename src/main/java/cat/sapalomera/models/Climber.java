package cat.sapalomera.models;

import java.time.LocalDate;

public class Climber {
    private final long id;
    private final String fullName;
    private final String nickname;
    private final LocalDate birthDate;
    private final String preferredStyle;

    public Climber(long id, String fullName, String nickname, LocalDate birthDate, String preferredStyle) {
        this.id = id;
        this.fullName = fullName;
        this.nickname = nickname;
        this.birthDate = birthDate;
        this.preferredStyle = preferredStyle;
    }

    public long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getNickname() {
        return nickname;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getPreferredStyle() {
        return preferredStyle;
    }

    @Override
    public String toString() {
        return "Climber{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", nickname='" + nickname + '\'' +
                ", birthDate=" + birthDate +
                ", preferredStyle='" + preferredStyle + '\'' +
                '}';
    }
}
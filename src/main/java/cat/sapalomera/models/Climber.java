package cat.sapalomera.models;

import java.time.LocalDate;

public class Climber {
    private final String fullName;
    private final String nickname;
    private final LocalDate birthDate;
    private final String preferredStyle;

    public Climber(String fullName, String nickname, LocalDate birthDate, String preferredStyle) {
        this.fullName = fullName;
        this.nickname = nickname;
        this.birthDate = birthDate;
        this.preferredStyle = preferredStyle;
    }

    @Override
    public String toString() {
        return "Climber{" +
                "fullName='" + fullName + '\'' +
                ", nickname='" + nickname + '\'' +
                ", birthDate=" + birthDate +
                ", preferredStyle='" + preferredStyle + '\'' +
                '}';
    }
}
package cat.sapalomera.model.entity;

import cat.sapalomera.model.enums.RouteType;
import java.time.LocalDate;

@SuppressWarnings("unused")
public class Climber {
    private long id;
    private String fullName;
    private String nickname;
    private LocalDate birthDate;
    private RouteType preferredStyle;

    public Climber() {
    }

    public Climber(long id, String fullName, String nickname, LocalDate birthDate, RouteType preferredStyle) {
        this.id = id;
        this.fullName = fullName;
        this.nickname = nickname;
        this.birthDate = birthDate;
        this.preferredStyle = preferredStyle;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public RouteType getPreferredStyle() {
        return preferredStyle;
    }

    public void setPreferredStyle(RouteType preferredStyle) {
        this.preferredStyle = preferredStyle;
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
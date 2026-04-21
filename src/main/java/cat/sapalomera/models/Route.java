package cat.sapalomera.models;

import java.time.LocalDate;

public class Route {
    private final long id;
    private final String name;
    private final String routeType;
    private final String difficulty;
    private final String status;
    private final LocalDate reopeningDate;
    private final long sectorId;
    private final long creatorId;

    public Route(long id, String name, String routeType, String difficulty, String status,
                 LocalDate reopeningDate, long sectorId, long creatorId) {
        this.id = id;
        this.name = name;
        this.routeType = routeType;
        this.difficulty = difficulty;
        this.status = status;
        this.reopeningDate = reopeningDate;
        this.sectorId = sectorId;
        this.creatorId = creatorId;
    }

    public long getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Route{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", routeType='" + routeType + '\'' +
                ", difficulty='" + difficulty + '\'' +
                ", status='" + status + '\'' +
                ", reopeningDate=" + reopeningDate +
                ", sectorId=" + sectorId +
                ", creatorId=" + creatorId +
                '}';
    }
}

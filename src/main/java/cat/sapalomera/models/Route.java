package cat.sapalomera.models;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class Route {
    private long id;
    private String name;
    private String routeType;
    private String difficulty;
    private String status;
    private Optional<LocalDate> reopeningDate;
    private long sectorId;
    private long creatorId;
    private List<RouteSection> routeSections;

    public Route() {
    }

    public Route(long id, String name, String routeType, String difficulty, String status,
                 Optional<LocalDate> reopeningDate, long sectorId, long creatorId, List<RouteSection> routeSections) {
        this.id = id;
        this.name = name;
        this.routeType = routeType;
        this.difficulty = difficulty;
        this.status = status;
        this.reopeningDate = reopeningDate;
        this.sectorId = sectorId;
        this.creatorId = creatorId;
        this.routeSections = routeSections;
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

    public String getRouteType() {
        return routeType;
    }

    public void setRouteType(String routeType) {
        this.routeType = routeType;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Optional<LocalDate> getReopeningDate() {
        return reopeningDate;
    }

    public void setReopeningDate(Optional<LocalDate> reopeningDate) {
        this.reopeningDate = reopeningDate;
    }

    public long getSectorId() {
        return sectorId;
    }

    public void setSectorId(long sectorId) {
        this.sectorId = sectorId;
    }

    public long getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(long creatorId) {
        this.creatorId = creatorId;
    }

    public List<RouteSection> getRouteSections() {
        return routeSections;
    }

    public void setRouteSections(List<RouteSection> routeSections) {
        this.routeSections = routeSections;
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

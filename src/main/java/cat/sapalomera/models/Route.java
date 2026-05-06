package cat.sapalomera.models;

import org.jetbrains.annotations.Nullable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class Route {
    private long id;
    private String name;
    private String routeType;
    private String difficulty;
    private String status;
    @Nullable
    private LocalDate reopeningDate;
    private long sectorId;
    private long creatorId;
    private List<RoutePitch> routePitches;

    public Route() {
    }

    public Route(long id,
                 String name,
                 String routeType,
                 String difficulty,
                 String status,
                 @Nullable LocalDate reopeningDate,
                 long sectorId,
                 long creatorId,
                 List<RoutePitch> routePitches) {
        this.id = id;
        this.name = name;
        this.routeType = routeType;
        this.difficulty = difficulty;
        this.status = status;
        this.reopeningDate = reopeningDate;
        this.sectorId = sectorId;
        this.creatorId = creatorId;
        this.routePitches = routePitches;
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
        return Optional.ofNullable(reopeningDate);
    }

    public void setReopeningDate(@Nullable LocalDate reopeningDate) {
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

    public List<RoutePitch> getRoutePitches() {
        return routePitches;
    }

    public void setRoutePitches(List<RoutePitch> routePitches) {
        this.routePitches = routePitches;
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

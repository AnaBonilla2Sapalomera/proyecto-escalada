package cat.sapalomera.model.entity;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.LocalDate;

@SuppressWarnings("unused")
public class Restriction {
    private long id;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    @Nullable
    private Long sectorId;
    @Nullable
    private Long routeId;

    public Restriction() {
    }

    public Restriction(long id,
                       @NotNull String description,
                       @NotNull LocalDate startDate,
                       @NotNull LocalDate endDate,
                       @Nullable Long sectorId,
                       @Nullable Long routeId) {
        this.id = id;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.sectorId = sectorId;
        this.routeId = routeId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public @Nullable Long getSectorId() {
        return sectorId;
    }

    public void setSectorId(@Nullable Long sectorId) {
        this.sectorId = sectorId;
    }

    public @Nullable Long getRouteId() {
        return routeId;
    }

    public void setRouteId(@Nullable Long routeId) {
        this.routeId = routeId;
    }

    @Override
    public String toString() {
        return "Restriction{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", sectorId=" + sectorId +
                ", routeId=" + routeId +
                '}';
    }
}

package cat.sapalomera.models;

public class RouteSection {
    private long id;
    private int sectionIndex;
    private double length;
    private String orientation; // N, NE, NO, SE, SO, E, O, S
    private String anchor;
    private String rockType;
    private long routeId;

    public RouteSection() {}

    public RouteSection(long id, int sectionIndex, double length, String orientation, String anchor, String rockType, long routeId) {
        this.id = id;
        this.sectionIndex = sectionIndex;
        this.length = length;
        this.orientation = orientation;
        this.anchor = anchor;
        this.rockType = rockType;
        this.routeId = routeId;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public int getSectionIndex() { return sectionIndex; }
    public void setSectionIndex(int sectionIndex) { this.sectionIndex = sectionIndex; }

    public double getLength() { return length; }
    public void setLength(double length) { this.length = length; }

    public String getOrientation() { return orientation; }
    public void setOrientation(String orientation) { this.orientation = orientation; }

    public String getAnchor() { return anchor; }
    public void setAnchor(String anchor) { this.anchor = anchor; }

    public String getRockType() { return rockType; }
    public void setRockType(String rockType) { this.rockType = rockType; }

    public long getRouteId() { return routeId; }
    public void setRouteId(long routeId) { this.routeId = routeId; }
}

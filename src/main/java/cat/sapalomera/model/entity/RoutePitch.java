package cat.sapalomera.model.entity;

import cat.sapalomera.model.enums.CardinalDirection;

@SuppressWarnings("unused")
public class RoutePitch {
    private long id;
    private int pitchIndex;
    private double length;
    private CardinalDirection orientation;
    private String anchor;
    private String rockType;
    private long routeId;

    public RoutePitch() {
    }

    public RoutePitch(long id, int pitchIndex, double length, CardinalDirection orientation, String anchor,
            String rockType, long routeId) {
        this.id = id;
        this.pitchIndex = pitchIndex;
        this.length = length;
        this.orientation = orientation;
        this.anchor = anchor;
        this.rockType = rockType;
        this.routeId = routeId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getPitchIndex() {
        return pitchIndex;
    }

    public void setPitchIndex(int pitchIndex) {
        this.pitchIndex = pitchIndex;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public CardinalDirection getOrientation() {
        return orientation;
    }

    public void setOrientation(CardinalDirection orientation) {
        this.orientation = orientation;
    }

    public String getAnchor() {
        return anchor;
    }

    public void setAnchor(String anchor) {
        this.anchor = anchor;
    }

    public String getRockType() {
        return rockType;
    }

    public void setRockType(String rockType) {
        this.rockType = rockType;
    }

    public long getRouteId() {
        return routeId;
    }

    public void setRouteId(long routeId) {
        this.routeId = routeId;
    }
}

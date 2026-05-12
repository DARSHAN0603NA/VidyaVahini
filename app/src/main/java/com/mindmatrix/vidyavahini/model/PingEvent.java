package com.mindmatrix.vidyavahini.model;

public class PingEvent {
    private String pingId;
    private String routeId;
    private String landmark;
    private String pinggedBy;
    private long timestamp;
    private int estimatedMinutesToCollege;

    public PingEvent() {}

    public PingEvent(String routeId, String landmark, String pinggedBy, int estimatedMinutes) {
        this.routeId = routeId;
        this.landmark = landmark;
        this.pinggedBy = pinggedBy;
        this.timestamp = System.currentTimeMillis();
        this.estimatedMinutesToCollege = estimatedMinutes;
    }

    public String getPingId() { return pingId; }
    public void setPingId(String pingId) { this.pingId = pingId; }

    public String getRouteId() { return routeId; }
    public void setRouteId(String routeId) { this.routeId = routeId; }

    public String getLandmark() { return landmark; }
    public void setLandmark(String landmark) { this.landmark = landmark; }

    public String getPinggedBy() { return pinggedBy; }
    public void setPinggedBy(String pinggedBy) { this.pinggedBy = pinggedBy; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public int getEstimatedMinutesToCollege() { return estimatedMinutesToCollege; }
    public void setEstimatedMinutesToCollege(int estimatedMinutesToCollege) {
        this.estimatedMinutesToCollege = estimatedMinutesToCollege;
    }

    public String getTimeAgo() {
        long diff = System.currentTimeMillis() - timestamp;
        long minutes = diff / 60000;
        if (minutes < 1) return "Just now";
        if (minutes == 1) return "1 min ago";
        return minutes + " mins ago";
    }
}

package com.mindmatrix.vidyavahini.model;

public class BusRoute {
    private String routeId;
    private String routeName;
    private String from;
    private String to;
    private String college;
    private String lastPingLocation;
    private long lastPingTime;
    private int etaMinutes;
    private boolean breakdown;

    public BusRoute() {}

    public BusRoute(String routeId, String routeName, String from, String to, String college) {
        this.routeId = routeId;
        this.routeName = routeName;
        this.from = from;
        this.to = to;
        this.college = college;
        this.lastPingLocation = "Route Start";
        this.lastPingTime = 0;
        this.etaMinutes = -1;
        this.breakdown = false;
    }

    public String getRouteId() { return routeId; }
    public void setRouteId(String routeId) { this.routeId = routeId; }

    public String getRouteName() { return routeName; }
    public void setRouteName(String routeName) { this.routeName = routeName; }

    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }

    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }

    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }

    public String getLastPingLocation() { return lastPingLocation; }
    public void setLastPingLocation(String lastPingLocation) { this.lastPingLocation = lastPingLocation; }

    public long getLastPingTime() { return lastPingTime; }
    public void setLastPingTime(long lastPingTime) { this.lastPingTime = lastPingTime; }

    public int getEtaMinutes() { return etaMinutes; }
    public void setEtaMinutes(int etaMinutes) { this.etaMinutes = etaMinutes; }

    public boolean isBreakdown() { return breakdown; }
    public void setBreakdown(boolean breakdown) { this.breakdown = breakdown; }

    public String getDisplayEta() {
        if (breakdown) return "Breakdown Reported";
        if (etaMinutes < 0) return "No data yet";
        if (etaMinutes == 0) return "Arriving now!";
        return "Bus expected in " + etaMinutes + " mins";
    }
}

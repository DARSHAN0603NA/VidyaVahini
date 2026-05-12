package com.mindmatrix.vidyavahini.repository;

import androidx.lifecycle.MutableLiveData;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.mindmatrix.vidyavahini.model.BusRoute;
import com.mindmatrix.vidyavahini.model.PingEvent;

import java.util.ArrayList;
import java.util.List;

public class RouteRepository {

    private static RouteRepository instance;
    private final DatabaseReference dbRef;

    private static final String ROUTES_NODE = "routes";
    private static final String PINGS_NODE = "pings";

    private RouteRepository() {
        dbRef = FirebaseDatabase.getInstance().getReference();
        seedDefaultRoutes();
    }

    public static RouteRepository getInstance() {
        if (instance == null) instance = new RouteRepository();
        return instance;
    }

    // ─── Seed sample routes so the app works out of the box ───────────────────
    private void seedDefaultRoutes() {
        dbRef.child(ROUTES_NODE).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                if (!snapshot.exists()) {
                    addRoute(new BusRoute("route_01", "Route 1 – NH48 Express",
                            "Karwar Bus Stand", "KLE College", "KLE College of Engineering"));
                    addRoute(new BusRoute("route_02", "Route 2 – Ankola Connect",
                            "Ankola", "SDM College", "SDM College Honnavar"));
                    addRoute(new BusRoute("route_03", "Route 3 – Bhatkal Link",
                            "Bhatkal", "NMAM Institute", "NMAM Institute of Technology"));
                }
            }
            @Override public void onCancelled(DatabaseError error) {}
        });
    }

    // ─── Routes ───────────────────────────────────────────────────────────────
    public void addRoute(BusRoute route) {
        dbRef.child(ROUTES_NODE).child(route.getRouteId()).setValue(route);
    }

    public MutableLiveData<List<BusRoute>> getAllRoutes() {
        MutableLiveData<List<BusRoute>> liveData = new MutableLiveData<>();
        dbRef.child(ROUTES_NODE).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                List<BusRoute> routes = new ArrayList<>();
                for (DataSnapshot child : snapshot.getChildren()) {
                    BusRoute r = child.getValue(BusRoute.class);
                    if (r != null) routes.add(r);
                }
                liveData.postValue(routes);
            }
            @Override public void onCancelled(DatabaseError error) {}
        });
        return liveData;
    }

    public MutableLiveData<BusRoute> getRoute(String routeId) {
        MutableLiveData<BusRoute> liveData = new MutableLiveData<>();
        dbRef.child(ROUTES_NODE).child(routeId).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                liveData.postValue(snapshot.getValue(BusRoute.class));
            }
            @Override public void onCancelled(DatabaseError error) {}
        });
        return liveData;
    }

    // ─── Ping ─────────────────────────────────────────────────────────────────
    public void sendPing(PingEvent ping) {
        String key = dbRef.child(PINGS_NODE).child(ping.getRouteId()).push().getKey();
        if (key != null) {
            ping.setPingId(key);
            dbRef.child(PINGS_NODE).child(ping.getRouteId()).child(key).setValue(ping);
            // Update the route's last known position + ETA
            dbRef.child(ROUTES_NODE).child(ping.getRouteId())
                    .child("lastPingLocation").setValue(ping.getLandmark());
            dbRef.child(ROUTES_NODE).child(ping.getRouteId())
                    .child("lastPingTime").setValue(ping.getTimestamp());
            dbRef.child(ROUTES_NODE).child(ping.getRouteId())
                    .child("etaMinutes").setValue(ping.getEstimatedMinutesToCollege());
            dbRef.child(ROUTES_NODE).child(ping.getRouteId())
                    .child("breakdown").setValue(false);
        }
    }

    public MutableLiveData<List<PingEvent>> getPingsForRoute(String routeId) {
        MutableLiveData<List<PingEvent>> liveData = new MutableLiveData<>();
        dbRef.child(PINGS_NODE).child(routeId)
                .limitToLast(10)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot snapshot) {
                        List<PingEvent> pings = new ArrayList<>();
                        for (DataSnapshot child : snapshot.getChildren()) {
                            PingEvent p = child.getValue(PingEvent.class);
                            if (p != null) pings.add(0, p); // newest first
                        }
                        liveData.postValue(pings);
                    }
                    @Override public void onCancelled(DatabaseError error) {}
                });
        return liveData;
    }

    // ─── Breakdown ────────────────────────────────────────────────────────────
    public void reportBreakdown(String routeId) {
        dbRef.child(ROUTES_NODE).child(routeId).child("breakdown").setValue(true);
        dbRef.child(ROUTES_NODE).child(routeId).child("etaMinutes").setValue(-1);
    }

    // ─── Safe-Reach (stub – extend with SMS/notification) ────────────────────
    public void sendSafeReach(String routeId, String studentName) {
        // In a real app: trigger Cloud Function → send SMS/push to parent
        // For this simulated version we just log to Firebase
        dbRef.child("safe_reach").push().setValue(
                "Student " + studentName + " reached via " + routeId +
                " at " + System.currentTimeMillis());
    }
}

package com.mindmatrix.vidyavahini.ui;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.mindmatrix.vidyavahini.model.BusRoute;
import com.mindmatrix.vidyavahini.model.PingEvent;
import com.mindmatrix.vidyavahini.repository.RouteRepository;

import java.util.List;

public class MainViewModel extends ViewModel {

    private final RouteRepository repository = RouteRepository.getInstance();

    public LiveData<List<BusRoute>> getAllRoutes() {
        return repository.getAllRoutes();
    }

    public LiveData<BusRoute> getRoute(String routeId) {
        return repository.getRoute(routeId);
    }

    public LiveData<List<PingEvent>> getPingsForRoute(String routeId) {
        return repository.getPingsForRoute(routeId);
    }

    public void sendPing(String routeId, String landmark, String studentName, int etaMinutes) {
        PingEvent ping = new PingEvent(routeId, landmark, studentName, etaMinutes);
        repository.sendPing(ping);
    }

    public void reportBreakdown(String routeId) {
        repository.reportBreakdown(routeId);
    }

    public void sendSafeReach(String routeId, String studentName) {
        repository.sendSafeReach(routeId, studentName);
    }
}

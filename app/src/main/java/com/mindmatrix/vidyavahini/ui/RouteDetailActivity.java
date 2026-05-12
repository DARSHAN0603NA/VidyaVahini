package com.mindmatrix.vidyavahini.ui;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.mindmatrix.vidyavahini.R;
import com.mindmatrix.vidyavahini.databinding.ActivityRouteDetailBinding;

public class RouteDetailActivity extends AppCompatActivity {

    private ActivityRouteDetailBinding binding;
    private MainViewModel viewModel;
    private PingHistoryAdapter pingAdapter;
    private String routeId, routeName, studentName;

    // Simulated landmarks with average ETA to college
    private static final String[] LANDMARKS = {
            "Bus Stand (Start)", "Old Bridge", "Market Circle",
            "Government Hospital", "Water Tank Junction",
            "Highway Toll", "College Gate (Arrived)"
    };
    private static final int[] ETA_MAP = { 35, 28, 22, 16, 10, 5, 0 };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRouteDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        routeId = getIntent().getStringExtra("route_id");
        routeName = getIntent().getStringExtra("route_name");

        SharedPreferences prefs = getSharedPreferences("vidya_prefs", MODE_PRIVATE);
        studentName = prefs.getString("student_name", "Unknown Student");

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(routeName);
        }

        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        // Route map (horizontal stops)
        setupRouteMap();

        // Ping history list
        pingAdapter = new PingHistoryAdapter();
        binding.rvPingHistory.setLayoutManager(new LinearLayoutManager(this));
        binding.rvPingHistory.setAdapter(pingAdapter);

        // Observe live route data
        viewModel.getRoute(routeId).observe(this, route -> {
            if (route == null) return;
            binding.tvEtaDisplay.setText(route.getDisplayEta());
            binding.tvLastSeenAt.setText("Last seen at: " + route.getLastPingLocation());

            if (route.isBreakdown()) {
                binding.tvEtaDisplay.setTextColor(Color.parseColor("#F44336"));
                binding.tvEtaDisplay.setBackgroundColor(Color.parseColor("#FFCDD2"));
            } else if (route.getEtaMinutes() <= 5 && route.getEtaMinutes() >= 0) {
                binding.tvEtaDisplay.setTextColor(Color.parseColor("#1B5E20"));
                binding.tvEtaDisplay.setBackgroundColor(Color.parseColor("#C8E6C9"));
            } else {
                binding.tvEtaDisplay.setTextColor(Color.parseColor("#1565C0"));
                binding.tvEtaDisplay.setBackgroundColor(Color.parseColor("#E3F2FD"));
            }
        });

        // Observe ping history
        viewModel.getPingsForRoute(routeId).observe(this, pings -> {
            pingAdapter.setPings(pings);
            binding.tvNoPings.setVisibility(pings.isEmpty() ? View.VISIBLE : View.GONE);
        });

        // BUS PING button
        binding.btnBusPing.setOnClickListener(v -> showPingDialog());

        // Report Breakdown
        binding.btnBreakdown.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Report Breakdown?")
                    .setMessage("Alert all students on this route about a breakdown?")
                    .setPositiveButton("Yes, Report", (d, w) -> {
                        viewModel.reportBreakdown(routeId);
                        Toast.makeText(this, "Breakdown reported. All students notified.", Toast.LENGTH_LONG).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        // Safe-Reach button
        binding.btnSafeReach.setOnClickListener(v -> {
            viewModel.sendSafeReach(routeId, studentName);
            Toast.makeText(this, "✅ Safe-Reach sent! Parents/friends notified.", Toast.LENGTH_LONG).show();
        });
    }

    private void showPingDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Bus just crossed…");

        View dialogView = getLayoutInflater().inflate(R.layout.dialog_ping, null);
        android.widget.Spinner spinnerLandmark = dialogView.findViewById(R.id.spinner_landmark);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, LANDMARKS);
        spinnerLandmark.setAdapter(adapter);

        builder.setView(dialogView);
        builder.setPositiveButton("Send Ping 🔔", (dialog, which) -> {
            int selectedIndex = spinnerLandmark.getSelectedItemPosition();
            String landmark = LANDMARKS[selectedIndex];
            int eta = ETA_MAP[selectedIndex];
            viewModel.sendPing(routeId, landmark, studentName, eta);
            Toast.makeText(this, "Ping sent! All students on this route updated.", Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void setupRouteMap() {
        // Add stop labels dynamically to the horizontal scroll
        for (String stop : LANDMARKS) {
            android.widget.TextView tv = new android.widget.TextView(this);
            tv.setText("🚏 " + stop);
            tv.setPadding(8, 8, 24, 8);
            tv.setTextSize(12);
            tv.setTextColor(Color.parseColor("#37474F"));
            binding.llRouteStops.addView(tv);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}

package com.mindmatrix.vidyavahini.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.mindmatrix.vidyavahini.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private MainViewModel viewModel;
    private RouteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);

        SharedPreferences prefs = getSharedPreferences("vidya_prefs", MODE_PRIVATE);
        String name = prefs.getString("student_name", "Student");
        binding.tvWelcome.setText("Welcome, " + name + " 🎒");

        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        adapter = new RouteAdapter(route -> {
            Intent intent = new Intent(this, RouteDetailActivity.class);
            intent.putExtra("route_id", route.getRouteId());
            intent.putExtra("route_name", route.getRouteName());
            startActivity(intent);
        });

        binding.rvRoutes.setLayoutManager(new LinearLayoutManager(this));
        binding.rvRoutes.setAdapter(adapter);


        viewModel.getAllRoutes().observe(this, routes -> {
            adapter.setRoutes(routes);
            binding.tvNoRoutes.setVisibility(
                    routes.isEmpty() ? android.view.View.VISIBLE : android.view.View.GONE);
        });
    }
}
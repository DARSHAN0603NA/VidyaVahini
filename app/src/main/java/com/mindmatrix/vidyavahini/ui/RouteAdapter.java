package com.mindmatrix.vidyavahini.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mindmatrix.vidyavahini.databinding.ItemRouteBinding;
import com.mindmatrix.vidyavahini.model.BusRoute;

import java.util.ArrayList;
import java.util.List;

public class RouteAdapter extends RecyclerView.Adapter<RouteAdapter.RouteViewHolder> {

    public interface OnRouteClickListener {
        void onRouteClick(BusRoute route);
    }

    private final List<BusRoute> routes = new ArrayList<>();
    private final OnRouteClickListener listener;

    public RouteAdapter(OnRouteClickListener listener) {
        this.listener = listener;
    }

    public void setRoutes(List<BusRoute> newRoutes) {
        routes.clear();
        routes.addAll(newRoutes);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RouteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemRouteBinding binding = ItemRouteBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new RouteViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RouteViewHolder holder, int position) {
        BusRoute route = routes.get(position);

        holder.binding.tvRouteName.setText(route.getRouteName());
        holder.binding.tvCollege.setText("College:"+route.getCollege());

        holder.binding.tvEta.setText(
                "ETA: " + route.getEtaMinutes() + " mins"
        );

        holder.binding.tvLastPing.setText(
                "Last Location: " + route.getLastPingLocation()
        );

        holder.itemView.setOnClickListener(v -> listener.onRouteClick(route));
    }

    @Override
    public int getItemCount() {
        return routes.size();
    }

    static class RouteViewHolder extends RecyclerView.ViewHolder {

        ItemRouteBinding binding;

        public RouteViewHolder(ItemRouteBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
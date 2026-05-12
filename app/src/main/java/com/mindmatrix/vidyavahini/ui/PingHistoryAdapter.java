package com.mindmatrix.vidyavahini.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mindmatrix.vidyavahini.R;
import com.mindmatrix.vidyavahini.model.PingEvent;

import java.util.ArrayList;
import java.util.List;

public class PingHistoryAdapter extends RecyclerView.Adapter<PingHistoryAdapter.PingVH> {

    private List<PingEvent> pings = new ArrayList<>();

    public void setPings(List<PingEvent> pings) {
        this.pings = pings;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PingVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_ping, parent, false);
        return new PingVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull PingVH holder, int position) {
        PingEvent ping = pings.get(position);
        holder.tvLandmark.setText("📍 " + ping.getLandmark());
        holder.tvBy.setText("Pinged by: " + ping.getPinggedBy());
        holder.tvTime.setText(ping.getTimeAgo());
        holder.tvEta.setText("ETA: " + ping.getEstimatedMinutesToCollege() + " mins");
    }

    @Override
    public int getItemCount() { return pings.size(); }

    static class PingVH extends RecyclerView.ViewHolder {
        TextView tvLandmark, tvBy, tvTime, tvEta;
        PingVH(@NonNull View itemView) {
            super(itemView);
            tvLandmark = itemView.findViewById(R.id.tv_ping_landmark);
            tvBy = itemView.findViewById(R.id.tv_ping_by);
            tvTime = itemView.findViewById(R.id.tv_ping_time);
            tvEta = itemView.findViewById(R.id.tv_ping_eta);
        }
    }
}

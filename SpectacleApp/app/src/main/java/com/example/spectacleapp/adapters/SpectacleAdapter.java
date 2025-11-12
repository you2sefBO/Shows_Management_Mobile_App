package com.example.spectacleapp.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.spectacleapp.R;
import com.example.spectacleapp.models.Spectacle;

import java.util.List;

public class SpectacleAdapter extends RecyclerView.Adapter<SpectacleAdapter.SpectacleViewHolder> {

    private final Context context;
    private List<Spectacle> spectacles;
    private final OnSpectacleClickListener listener;

    public interface OnSpectacleClickListener {
        void onSpectacleClick(Spectacle spectacle);
    }

    public SpectacleAdapter(Context context, List<Spectacle> spectacles, OnSpectacleClickListener listener) {
        this.context = context;
        this.spectacles = spectacles;
        this.listener = listener;
    }

    @SuppressLint("NotifyDataSetChanged")
    public void setList(List<Spectacle> newSpectacles) {
        this.spectacles = newSpectacles;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SpectacleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_spectacle, parent, false);
        return new SpectacleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SpectacleViewHolder holder, int position) {
        Spectacle spectacle = spectacles.get(position);
        holder.titleTextView.setText(spectacle.getTitre());
        holder.typeTextView.setText(spectacle.getType());
        holder.dateTextView.setText(spectacle.getDateS());
        holder.locationTextView.setText(spectacle.getLieu().getNomLieu());

        Glide.with(context)
                .load(spectacle.getImageUrl())
                .placeholder(R.drawable.image_placeholder_rounded)
                .into(holder.imageView);

        holder.itemView.setOnClickListener(v -> listener.onSpectacleClick(spectacle));
    }

    @Override
    public int getItemCount() {
        return spectacles != null ? spectacles.size() : 0;
    }

    static class SpectacleViewHolder extends RecyclerView.ViewHolder {
        TextView titleTextView, typeTextView, dateTextView, locationTextView;
        ImageView imageView;

        public SpectacleViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.spectacle_title);
            typeTextView = itemView.findViewById(R.id.spectacle_type);
            dateTextView = itemView.findViewById(R.id.spectacle_date);
            locationTextView = itemView.findViewById(R.id.spectacle_location);
            imageView = itemView.findViewById(R.id.spectacle_image);
        }
    }
}

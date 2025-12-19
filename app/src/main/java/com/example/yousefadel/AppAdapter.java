package com.example.yousefadel;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AppAdapter extends RecyclerView.Adapter<AppAdapter.AppViewHolder> {

    private final List<AppItem> items;

    public AppAdapter(List<AppItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public AppViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_app, parent, false);
        return new AppViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppViewHolder holder, int position) {
        AppItem item = items.get(position);
        holder.textAppName.setText(item.getName());
        holder.imageApp.setImageResource(item.getImageResId());
        holder.textRating.setText(String.valueOf(item.getRating()));
        holder.textSize.setText(item.getSize());
        holder.textDownloads.setText(item.getDownloads());
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class AppViewHolder extends RecyclerView.ViewHolder {
        final ImageView imageApp;
        final TextView textAppName;
        final TextView textRating;
        final TextView textSize;
        final TextView textDownloads;

        AppViewHolder(@NonNull View itemView) {
            super(itemView);
            imageApp = itemView.findViewById(R.id.imageApp);
            textAppName = itemView.findViewById(R.id.textAppName);
            textRating = itemView.findViewById(R.id.textRating);
            textSize = itemView.findViewById(R.id.textSize);
            textDownloads = itemView.findViewById(R.id.textDownloads);
        }
    }
}


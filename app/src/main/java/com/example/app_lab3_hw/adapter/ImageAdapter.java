package com.example.app_lab3_hw.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.app_lab3_hw.R;
import com.example.app_lab3_hw.model.ProcessedImage;

import java.util.List;

import com.bumptech.glide.Glide;

public class ImageAdapter extends RecyclerView.Adapter<ImageAdapter.ViewHolder> {

    private List<ProcessedImage> list;

    public ImageAdapter(List<ProcessedImage> list) {
        this.list = list;
    }

    public void setData(List<ProcessedImage> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView txt;

        ViewHolder(View v) {
            super(v);
            img = v.findViewById(R.id.img);
            txt = v.findViewById(R.id.txt);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_image, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ProcessedImage item = list.get(position);

        // Text
        holder.txt.setText(item.labels.toString());

        // Load image bằng Glide
        Glide.with(holder.img.getContext())
                .load(item.imageUrl)
                .placeholder(R.drawable.ic_launcher_background) // optional
                .error(R.drawable.ic_launcher_background)       // optional
                .into(holder.img);
    }

    @Override
    public int getItemCount() {
        return list != null ? list.size() : 0;
    }
}
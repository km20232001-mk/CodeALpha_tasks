package com.example.flashcardquizapp;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.res.ColorStateList;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FolderAdapter extends RecyclerView.Adapter<FolderAdapter.ViewHolder> {

    public interface OnFolderClickListener {
        void onFolderClick(Folder folder);
    }

    private List<Folder> folderList;
    private Context context;
    private OnFolderClickListener listener;

    public FolderAdapter(Context context, List<Folder> folderList, OnFolderClickListener listener) {
        this.context = context;
        this.folderList = folderList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_folder, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Folder folder = folderList.get(position);

        holder.tvFolderName.setText(folder.getName());

        holder.imgFolder.setImageTintList(
                ColorStateList.valueOf(folder.getColor())
        );


        // Click → open activity or listener
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onFolderClick(folder);
            }
        });

        // Long click → delete folder
        holder.itemView.setOnLongClickListener(v -> {

            new AlertDialog.Builder(context)
                    .setTitle("Delete Folder?")
                    .setMessage("Are you sure you want to delete \"" + folder.getName() + "\"?")
                    .setPositiveButton("Delete", (dialog, which) -> {

                        folderList.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, folderList.size());
                        if (context instanceof FolderActivity) {
                            ((FolderActivity) context).saveFolders();
                        }

                    })
                    .setNegativeButton("Cancel", null)
                    .show();
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return folderList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgFolder; // optional if you have icon
        TextView tvFolderName;

        ViewHolder(View itemView) {
            super(itemView);
            imgFolder = itemView.findViewById(R.id.imgFolder);
            tvFolderName = itemView.findViewById(R.id.tvFolderName);
        }
    }
}

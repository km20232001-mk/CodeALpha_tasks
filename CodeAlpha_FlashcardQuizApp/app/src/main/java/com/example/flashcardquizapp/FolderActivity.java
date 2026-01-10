package com.example.flashcardquizapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class FolderActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button btnCreateFolder;
    FolderAdapter adapter;
    ArrayList<Folder> folderList;

    private static final String PREF_NAME = "folder_pref";
    private static final String KEY_FOLDERS = "folder_names";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.folder_activity);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.folder_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.recyclerFolders);
        btnCreateFolder = findViewById(R.id.btnCreateFolder);

        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));

        // Initialize colors
        int[] colors = {
                Color.parseColor("#FF6F91"), // pink
                Color.parseColor("#6A5ACD"), // purple
                Color.parseColor("#00B4D8"), // blue
                Color.parseColor("#F4A261")  // orange
        };

        folderList = new ArrayList<>();
        loadFolders(colors); // ✅ Load folders from SharedPreferences or defaults

        adapter = new FolderAdapter(this, folderList, folder -> {
            // Folder click → open FlashcardsActivity
            Intent intent = new Intent(FolderActivity.this, FlashcardsActivity.class);
            intent.putExtra("folder_name", folder.getName());
            startActivity(intent);
        });

        recyclerView.setAdapter(adapter);

        // Create New Folder button click
        btnCreateFolder.setOnClickListener(v -> showCreateFolderDialog(colors));
    }

    // ------------------ FOLDER SAVE & LOAD ------------------

    public void saveFolders() {
        SharedPreferences sp = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();

        StringBuilder sb = new StringBuilder();
        for (Folder folder : folderList) {
            sb.append(folder.getName()).append(",");
        }

        editor.putString(KEY_FOLDERS, sb.toString());
        editor.apply();
    }

    private void loadFolders(int[] colors) {
        SharedPreferences sp = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        String data = sp.getString(KEY_FOLDERS, "");

        folderList.clear();

        if (!data.isEmpty()) {
            String[] names = data.split(",");
            for (int i = 0; i < names.length; i++) {
                folderList.add(new Folder(names[i], colors[i % colors.length]));
            }
        } else {
            // First-time default folders
            folderList.add(new Folder("Math", colors[0]));
            folderList.add(new Folder("Science", colors[1]));
            folderList.add(new Folder("English", colors[2]));
            folderList.add(new Folder("History", colors[3]));
            saveFolders(); // save defaults once
        }
    }

    // ------------------ CREATE FOLDER ------------------

    private void showCreateFolderDialog(int[] colors) {
        EditText input = new EditText(this);
        input.setHint("Enter folder name");

        new AlertDialog.Builder(this)
                .setTitle("Create New Folder")
                .setView(input)
                .setPositiveButton("Create", (dialog, which) -> {
                    String folderName = input.getText().toString().trim();

                    if (!TextUtils.isEmpty(folderName)) {
                        // Assign color cyclically
                        int color = colors[folderList.size() % colors.length];
                        folderList.add(new Folder(folderName, color));
                        adapter.notifyItemInserted(folderList.size() - 1);
                        saveFolders(); // ✅ Save new folder
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}

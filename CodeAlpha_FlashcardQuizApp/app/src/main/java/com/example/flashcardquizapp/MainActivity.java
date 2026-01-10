package com.example.flashcardquizapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView tvTitle, tvTagline;
    Button btnStart;
    ImageView bgImage;
    View colorGlow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔹 Find Views
        tvTitle = findViewById(R.id.tvTitle);
        tvTagline = findViewById(R.id.tvTagline);
        btnStart = findViewById(R.id.btnStart);
        bgImage = findViewById(R.id.bgImage);
        colorGlow = findViewById(R.id.colorGlow);

        // 🔹 Load animations
        Animation titleAnim = AnimationUtils.loadAnimation(this, R.anim.flashy_title);
        Animation challengeAnim = AnimationUtils.loadAnimation(this, R.anim.challenge_text);
        Animation glowAnim = AnimationUtils.loadAnimation(this, R.anim.glow_move);
        glowAnim.setRepeatCount(Animation.INFINITE);
        glowAnim.setRepeatMode(Animation.REVERSE);

        // 🔹 Start background glow animation
        colorGlow.startAnimation(glowAnim);

        // 🔹 Title animation
        tvTitle.setVisibility(View.VISIBLE);
        tvTitle.startAnimation(titleAnim);

        // 🔹 Tagline + Button animation (delayed)
        tvTagline.postDelayed(() -> {
            tvTagline.setVisibility(View.VISIBLE);
            tvTagline.startAnimation(challengeAnim);

            btnStart.setVisibility(View.VISIBLE);
        }, 600);

        // 🔹 Button click → Folder page
        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FolderActivity.class);
            startActivity(intent);
        });

    }
    @Override
    protected void onResume() {
        super.onResume();
        Animation glowAnim = AnimationUtils.loadAnimation(this, R.anim.glow_move);
        glowAnim.setRepeatCount(Animation.INFINITE);
        glowAnim.setRepeatMode(Animation.REVERSE);
        colorGlow.startAnimation(glowAnim);
    }

}

package com.example.flashcardquizapp;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;

public class FlashcardDialog extends Dialog {

    public interface OnFlashcardSaved {
        void onSaved(String question, String answer);
    }

    public FlashcardDialog(@NonNull Context context, FlashcardsActivity.Flashcard flashcard, OnFlashcardSaved listener) {
        super(context);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_flashcard);

        EditText etQuestion = findViewById(R.id.etQuestion);
        EditText etAnswer = findViewById(R.id.etAnswer);

        // If editing, prefill
        if (flashcard != null) {
            etQuestion.setText(flashcard.getQuestion());
            etAnswer.setText(flashcard.getAnswer());
        }
    }
}

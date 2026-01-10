package com.example.flashcardquizapp;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;

public class FlashcardsActivity extends AppCompatActivity {

    private TextView txtFolderTitle, txtFlashcardContent;
    private CardView cardFlashcard;
    private Button btnShowAnswer, btnNext, btnPrevious, btnAddFlashcard, btnEditFlashcard, btnDeleteFlashcard;

    private ArrayList<Flashcard> flashcards;
    private int currentIndex = 0;
    private boolean showingAnswer = false;

    private static final String PREF_NAME = "flashcard_pref";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashcards);

        // Initialize views
        txtFolderTitle = findViewById(R.id.txtFolderTitle);
        txtFlashcardContent = findViewById(R.id.txtFlashcardContent);
        cardFlashcard = findViewById(R.id.cardFlashcard);
        btnShowAnswer = findViewById(R.id.btnShowAnswer);
        btnNext = findViewById(R.id.btnNext);
        btnPrevious = findViewById(R.id.btnPrevious);
        btnAddFlashcard = findViewById(R.id.btnAddFlashcard);
        btnEditFlashcard = findViewById(R.id.btnEditFlashcard);
        btnDeleteFlashcard = findViewById(R.id.btnDeleteFlashcard);

        // Folder name from intent
        String folderName = getIntent().getStringExtra("folder_name");
        txtFolderTitle.setText("Flashcards for: " + folderName);

        // Load flashcards from SharedPreferences or defaults
        flashcards = loadFlashcards(folderName);

        // Show first flashcard
        if (!flashcards.isEmpty()) {
            showFlashcard(currentIndex);
        }

        // Button click listeners
        btnShowAnswer.setOnClickListener(v -> flipFlashcard());

        btnNext.setOnClickListener(v -> {
            if (currentIndex < flashcards.size() - 1) {
                currentIndex++;
                showingAnswer = false;
                showFlashcard(currentIndex);
            }
        });

        btnPrevious.setOnClickListener(v -> {
            if (currentIndex > 0) {
                currentIndex--;
                showingAnswer = false;
                showFlashcard(currentIndex);
            }
        });

        btnAddFlashcard.setOnClickListener(v -> showFlashcardDialog(folderName, null, -1));

        btnEditFlashcard.setOnClickListener(v -> {
            if (!flashcards.isEmpty()) {
                Flashcard current = flashcards.get(currentIndex);
                showFlashcardDialog(folderName, current, currentIndex);
            }
        });

        btnDeleteFlashcard.setOnClickListener(v -> {
            if (!flashcards.isEmpty()) {
                flashcards.remove(currentIndex);
                if (currentIndex >= flashcards.size()) currentIndex = flashcards.size() - 1;
                saveFlashcards(folderName, flashcards);
                showingAnswer = false;
                if (!flashcards.isEmpty()) showFlashcard(currentIndex);
                else txtFlashcardContent.setText("No flashcards");
            }
        });
    }

    private void showFlashcard(int index) {
        txtFlashcardContent.setText(flashcards.get(index).getQuestion());
        btnShowAnswer.setText("Show Answer");
    }

    private void flipFlashcard() {
        AnimatorSet flipOut = (AnimatorSet) AnimatorInflater.loadAnimator(this, R.animator.flip_out);
        AnimatorSet flipIn = (AnimatorSet) AnimatorInflater.loadAnimator(this, R.animator.flip_in);

        flipOut.setTarget(cardFlashcard);
        flipIn.setTarget(cardFlashcard);

        flipOut.start();

        flipOut.addListener(new android.animation.AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(android.animation.Animator animation) {
                if (showingAnswer) {
                    txtFlashcardContent.setText(flashcards.get(currentIndex).getQuestion());
                    btnShowAnswer.setText("Show Answer");
                } else {
                    txtFlashcardContent.setText(flashcards.get(currentIndex).getAnswer());
                    btnShowAnswer.setText("Show Question");
                }
                showingAnswer = !showingAnswer;
                flipIn.start();
            }
        });
    }

    private void showFlashcardDialog(String folderName, Flashcard flashcard, int index) {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_flashcard, null);
        EditText etQuestion = view.findViewById(R.id.etQuestion);
        EditText etAnswer = view.findViewById(R.id.etAnswer);

        if (flashcard != null) {
            etQuestion.setText(flashcard.getQuestion());
            etAnswer.setText(flashcard.getAnswer());
        }

        new AlertDialog.Builder(this)
                .setTitle(flashcard == null ? "Add Flashcard" : "Edit Flashcard")
                .setView(view)
                .setPositiveButton("Save", (dialog, which) -> {
                    String q = etQuestion.getText().toString().trim();
                    String a = etAnswer.getText().toString().trim();
                    if (!q.isEmpty() && !a.isEmpty()) {
                        if (flashcard == null) {
                            flashcards.add(new Flashcard(q, a));
                            currentIndex = flashcards.size() - 1;
                        } else {
                            flashcards.set(index, new Flashcard(q, a));
                            currentIndex = index;
                        }
                        saveFlashcards(folderName, flashcards);
                        showingAnswer = false;
                        showFlashcard(currentIndex);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // ----------------- Persistence -----------------
    private void saveFlashcards(String folderName, ArrayList<Flashcard> cards) {
        SharedPreferences sp = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        Gson gson = new Gson();
        editor.putString(folderName, gson.toJson(cards));
        editor.apply();
    }

    private ArrayList<Flashcard> loadFlashcards(String folderName) {
        SharedPreferences sp = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        String data = sp.getString(folderName, null);
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Flashcard>>() {}.getType();
        ArrayList<Flashcard> list = gson.fromJson(data, type);

        if (list == null || list.isEmpty()) {
            list = getDefaultFlashcards(folderName);
            saveFlashcards(folderName, list);
        }
        return list;
    }

    private ArrayList<Flashcard> getDefaultFlashcards(String folderName) {
        ArrayList<Flashcard> list = new ArrayList<>();
        switch (folderName) {
            case "Math":
                list.add(new Flashcard("What is 2+2?", "4"));
                list.add(new Flashcard("5 + 7?", "12"));
                list.add(new Flashcard("10-3?", "7"));
                list.add(new Flashcard("6*6?", "36"));
                list.add(new Flashcard("Square root of 49?", "7"));
                list.add(new Flashcard("12/4?", "3"));
                list.add(new Flashcard("7+8?", "15"));
                list.add(new Flashcard("9*5?", "45"));
                list.add(new Flashcard("15-6?", "9"));
                list.add(new Flashcard("8+11?", "19"));
                break;
            case "Science":
                list.add(new Flashcard("Water chemical formula?", "H2O"));
                list.add(new Flashcard("Planet closest to sun?", "Mercury"));
                list.add(new Flashcard("Gas we breathe?", "Oxygen"));
                list.add(new Flashcard("Force = mass*?", "Acceleration"));
                list.add(new Flashcard("Light speed?", "3*10^8 m/s"));
                list.add(new Flashcard("Atoms made of?", "Protons, neutrons, electrons"));
                list.add(new Flashcard("Boiling point of water?", "100°C"));
                list.add(new Flashcard("State of matter?", "Solid, liquid, gas"));
                list.add(new Flashcard("pH of neutral water?", "7"));
                list.add(new Flashcard("Unit of energy?", "Joule"));
                break;
            case "English":
                list.add(new Flashcard("Synonym of 'happy'?", "Joyful"));
                list.add(new Flashcard("Antonym of 'hot'?", "Cold"));
                list.add(new Flashcard("Plural of 'mouse'?", "Mice"));
                list.add(new Flashcard("Past tense of 'go'?", "Went"));
                list.add(new Flashcard("Opposite of 'big'?", "Small"));
                list.add(new Flashcard("Synonym of 'fast'?", "Quick"));
                list.add(new Flashcard("Antonym of 'light'?", "Dark"));
                list.add(new Flashcard("Plural of 'child'?", "Children"));
                list.add(new Flashcard("Past tense of 'eat'?", "Ate"));
                list.add(new Flashcard("Synonym of 'smart'?", "Intelligent"));
                break;
            case "History":
                list.add(new Flashcard("Who discovered America?", "Columbus"));
                list.add(new Flashcard("First President of USA?", "George Washington"));
                list.add(new Flashcard("Year of French Revolution?", "1789"));
                list.add(new Flashcard("Who was Napoleon?", "French general"));
                list.add(new Flashcard("Capital of Ancient Egypt?", "Memphis"));
                list.add(new Flashcard("First man on moon?", "Neil Armstrong"));
                list.add(new Flashcard("Fall of Berlin Wall?", "1989"));
                list.add(new Flashcard("Start of WW1?", "1914"));
                list.add(new Flashcard("End of WW2?", "1945"));
                list.add(new Flashcard("Great Wall built in?", "China"));
                break;
        }
        return list;
    }

    // ----------------- Inner Flashcard class -----------------
    public static class Flashcard {
        private final String question;
        private final String answer;

        public Flashcard(String question, String answer) {
            this.question = question;
            this.answer = answer;
        }

        public String getQuestion() { return question; }
        public String getAnswer() { return answer; }
    }
}

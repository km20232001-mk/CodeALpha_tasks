package com.example.quotepop;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class QuoteActivity extends AppCompatActivity {

    TextView quoteText, authorText;
    Button newQuoteButton;

    String[][] quotes = {

            {"The best way to predict the future is to create it.", "Peter Drucker"},
            {"Success usually comes to those who are too busy to be looking for it.", "Henry David Thoreau"},
            {"Don’t watch the clock; do what it does. Keep going.", "Sam Levenson"},
            {"The only limit to our realization of tomorrow is our doubts of today.", "Franklin D. Roosevelt"},
            {"In the middle of every difficulty lies opportunity.", "Albert Einstein"},
            {"Believe you can and you're halfway there.", "Theodore Roosevelt"},
            {"Happiness is not something ready-made. It comes from your own actions.", "Dalai Lama"},
            {"Success is not final, failure is not fatal: It is the courage to continue that counts.", "Winston Churchill"},
            {"What you get by achieving your goals is not as important as what you become by achieving your goals.", "Zig Ziglar"},
            {"Dream big and dare to fail.", "Norman Vaughan"},

            {"Act as if what you do makes a difference. It does.", "William James"},
            {"Hardships often prepare ordinary people for an extraordinary destiny.", "C.S. Lewis"},
            {"Start where you are. Use what you have. Do what you can.", "Arthur Ashe"},
            {"Opportunities don't happen. You create them.", "Chris Grosser"},
            {"The secret of getting ahead is getting started.", "Mark Twain"},
            {"Everything you’ve ever wanted is on the other side of fear.", "George Addair"},
            {"Turn your wounds into wisdom.", "Oprah Winfrey"},
            {"If you are not willing to risk the usual, you will have to settle for the ordinary.", "Jim Rohn"},
            {"The harder the conflict, the more glorious the triumph.", "Thomas Paine"},
            {"Quality is not an act, it is a habit.", "Aristotle"},

            {"Small steps every day lead to big results.", "Unknown"},
            {"Do one thing every day that scares you.", "Eleanor Roosevelt"},
            {"Your time is limited, so don’t waste it living someone else’s life.", "Steve Jobs"},
            {"The journey of a thousand miles begins with one step.", "Lao Tzu"},
            {"Discipline is the bridge between goals and accomplishment.", "Jim Rohn"},
            {"Don’t limit your challenges. Challenge your limits.", "Unknown"},
            {"Success is walking from failure to failure with no loss of enthusiasm.", "Winston Churchill"},
            {"If opportunity doesn’t knock, build a door.", "Milton Berle"},
            {"Great things are done by a series of small things brought together.", "Vincent Van Gogh"},
            {"You miss 100% of the shots you don’t take.", "Wayne Gretzky"},

            {"Courage is resistance to fear, mastery of fear—not absence of fear.", "Mark Twain"},
            {"It always seems impossible until it’s done.", "Nelson Mandela"},
            {"Do not wait for leaders; do it alone, person to person.", "Mother Teresa"},
            {"Everything has beauty, but not everyone sees it.", "Confucius"},
            {"Perseverance is not a long race; it is many short races one after the other.", "Walter Elliot"},
            {"Work hard in silence, let success make the noise.", "Frank Ocean"},
            {"Great minds discuss ideas; average minds discuss events; small minds discuss people.", "Eleanor Roosevelt"},
            {"Don’t be afraid to give up the good to go for the great.", "John D. Rockefeller"},
            {"Success doesn’t come from what you do occasionally, it comes from what you do consistently.", "Marie Forleo"},
            {"The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"}
    };

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enable edge-to-edge layout
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quote);

        // Adjust padding for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI elements
        quoteText = findViewById(R.id.quoteText);
        authorText = findViewById(R.id.authorText);
        newQuoteButton = findViewById(R.id.newQuoteButton);

        // Show a random quote at app launch
        showRandomQuote();

        // Button click to show new quote
        newQuoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showRandomQuote();
            }
        });
    }

    // Function to display random quote
    private void showRandomQuote() {
        Random random = new Random();
        int index = random.nextInt(quotes.length);
        quoteText.setText("\"" + quotes[index][0] + "\"");
        authorText.setText("- " + quotes[index][1]);

        // Optional: simple slide-in animation
        quoteText.startAnimation(android.view.animation.AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left));
        authorText.startAnimation(android.view.animation.AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left));
    }
}

package com.v2v.expensetracker; // Replace with your actual package name

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.v2v.expensetracker.MainActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash); // Set the layout for this activity

        // Find the "Get Started" button by its ID
        Button getStartedButton = findViewById(R.id.getStartedButton);

        // Set an OnClickListener for the button
        getStartedButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to start the MainActivity
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent); // Start the MainActivity
                finish(); // Finish SplashActivity so user can't go back to it
            }
        });
    }
}

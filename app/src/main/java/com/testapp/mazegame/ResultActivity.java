package com.testapp.mazegame;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private Button restartButton;
    private Button menuButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        restartButton = findViewById(R.id.restartButton);
        menuButton = findViewById(R.id.menuButton);

        // start a new game
        restartButton.setOnClickListener(v -> {

            Intent intent =
                    new Intent(ResultActivity.this,
                            GameActivity.class);

            startActivity(intent);
            finish();
        });

        // return to the main menu
        menuButton.setOnClickListener(v -> {

            Intent intent =
                    new Intent(ResultActivity.this,
                            MainActivity.class);

            // clear activities above Main activity
            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
            );

            startActivity(intent);
            finish();
        });
    }
}
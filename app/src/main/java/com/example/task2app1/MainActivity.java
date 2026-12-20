package com.example.task2app1;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final int STAGE_SELECT = 1;
    private static final int STAGE_SQUEEZE = 2;
    private static final int STAGE_DRINK = 3;
    private static final int STAGE_RESTART = 4;

    private int currentStage = STAGE_SELECT;
    private int squeezeCount = 0;

    private ImageButton lemonImage;
    private TextView instructionText;
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lemonImage = findViewById(R.id.lemonImage);
        instructionText = findViewById(R.id.instructionText);

        updateUi();
        lemonImage.setOnClickListener(v -> handleTap());
    }

    private void handleTap() {
        switch (currentStage) {
            case STAGE_SELECT:
                currentStage = STAGE_SQUEEZE;
                squeezeCount = random.nextInt(4) + 2;
                break;

            case STAGE_SQUEEZE:
                squeezeCount--;
                if (squeezeCount <= 0) {
                    currentStage = STAGE_DRINK;
                }
                break;

            case STAGE_DRINK:
                currentStage = STAGE_RESTART;
                break;

            case STAGE_RESTART:
            default:
                currentStage = STAGE_SELECT;
                break;
        }
        updateUi();
    }

    private void updateUi() {
        switch (currentStage) {
            case STAGE_SELECT:
                instructionText.setText("Tap the lemon tree to select a lemon");
                lemonImage.setImageResource(R.drawable.lemon_tree);
                break;

            case STAGE_SQUEEZE:
                instructionText.setText("Keep tapping the lemon to squeeze it");
                lemonImage.setImageResource(R.drawable.lemon_squeeze);
                break;

            case STAGE_DRINK:
                instructionText.setText("Tap the lemonade to drink it");
                lemonImage.setImageResource(R.drawable.lemon_drink);
                break;

            case STAGE_RESTART:
            default:
                instructionText.setText("Tap the empty glass to start again");
                lemonImage.setImageResource(R.drawable.lemon_restart);
                break;
        }
    }
}
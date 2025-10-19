package com.example.dariasecond;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
    private Button clickButton;
    private Button resetButton;
    private int clickCount = 0;
    private final int MAX_CLICKS = 20;
    private boolean isBroken = false;
    private int defaultButtonColor;
    private int brokenButtonColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        clickButton = findViewById(R.id.click_button);
        resetButton = findViewById(R.id.reset_button);
        defaultButtonColor = ContextCompat.getColor(this, R.color.button_red);
        brokenButtonColor = ContextCompat.getColor(this, R.color.broken_red);
        clickButton.setBackgroundColor(defaultButtonColor);
        resetButton.setBackgroundColor(defaultButtonColor);
        updateClickButtonText();

        clickButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isBroken) {
                    return;
                }
                clickCount++;
                updateClickButtonText();
                if (clickCount >= MAX_CLICKS) {
                    breakButton();
                }
            }
        });

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetCounter();
            }
        });
    }

    private void updateClickButtonText() {
        if (isBroken) {
            clickButton.setText("Unclickable!");
        } else {
            clickButton.setText("Clicks: " + clickCount);
        }
    }

    private void breakButton() {
        isBroken = true;
        clickButton.setEnabled(false);
        clickButton.setBackgroundColor(brokenButtonColor);
        updateClickButtonText();
        Toast.makeText(this, "Button has broken!", Toast.LENGTH_SHORT).show();
    }

    private void resetCounter() {
        clickCount = 0;
        isBroken = false;
        clickButton.setEnabled(true);
        clickButton.setBackgroundColor(defaultButtonColor);
        updateClickButtonText();
        Toast.makeText(this, "Count is reset.", Toast.LENGTH_SHORT).show();
    }
}
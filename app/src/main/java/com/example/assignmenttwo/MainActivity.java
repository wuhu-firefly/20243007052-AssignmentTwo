package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Home screen: shows the Whack-a-Mole banner and the two navigation buttons.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Opens the game board. Wired up from activity_main.xml with android:onClick.
     *
     * @param view the button that was clicked
     */
    public void onCLickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    /**
     * Opens the top five scores. Wired up from activity_main.xml with android:onClick.
     *
     * @param view the button that was clicked
     */
    public void onCLickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
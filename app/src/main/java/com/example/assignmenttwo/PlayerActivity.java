package com.example.assignmenttwo;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * Shown when the countdown finishes: displays the score, asks for a name and an avatar
 * colour, then saves the result on the leaderboard.
 */
public class PlayerActivity extends AppCompatActivity {

    /** Displays the score of the game that has just finished. */
    private TextView tv_playerscore;

    /** Where the player types their name. */
    private EditText et_playername;

    /** The six avatar colours. */
    private RadioGroup rg_avatar;

    /** The score passed over from GameActivity. */
    private int finalScore;

    /** The one shared leaderboard. */
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra(GameActivity.EXTRA_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));

        leaderboardInstance = Leaderboard.getInstance();

        // The keyboard covers the Submit button, so pressing Enter hides it again.
        et_playername.setOnEditorActionListener((view, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE
                    || (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER
                    && event.getAction() == KeyEvent.ACTION_DOWN)) {
                hideKeyboard(view);
                return true;
            }
            return false;
        });
    }

    /**
     * Closes the on-screen keyboard so the Submit button can be seen again.
     *
     * @param view any view in the current window
     */
    private void hideKeyboard(View view) {
        InputMethodManager keyboard =
                (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        keyboard.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /**
     * Saves the entry and opens the leaderboard. Wired up from activity_player.xml.
     *
     * @param view the Submit button
     */
    public void onCLickSubmit(View view) {
        String playerName = et_playername.getText().toString().trim();

        if (playerName.isEmpty()) {
            et_playername.setError(getString(R.string.error_name_required));
            et_playername.requestFocus();
            return;
        }

        Player player = new Player(playerName, getSelectedAvatar(), finalScore);
        leaderboardInstance.updateLeaderboard(player);

        startActivity(new Intent(this, LeaderboardActivity.class));
    }

    /**
     * @return the mole avatar that matches the selected radio button; Grey is the default
     */
    private Drawable getSelectedAvatar() {
        int checkedId = rg_avatar.getCheckedRadioButtonId();
        int avatarResId;

        if (checkedId == R.id.rb_blue) {
            avatarResId = R.drawable.img_blue_mole;
        } else if (checkedId == R.id.rb_orange) {
            avatarResId = R.drawable.img_orange_mole;
        } else if (checkedId == R.id.rb_green) {
            avatarResId = R.drawable.img_green_mole;
        } else if (checkedId == R.id.rb_purple) {
            avatarResId = R.drawable.img_purple_mole;
        } else if (checkedId == R.id.rb_pink) {
            avatarResId = R.drawable.img_pink_mole;
        } else {
            avatarResId = R.drawable.img_grey_mole;
        }

        return ContextCompat.getDrawable(this, avatarResId);
    }
}
package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Displays the five best scores, read from the shared {@link Leaderboard}.
 */
public class LeaderboardActivity extends AppCompatActivity {

    /** The layout always shows five rows. */
    private static final int ROW_COUNT = 5;

    /** Avatar ImageView of each row, rank 1 to 5. */
    private final int[] avatarIds = {
            R.id.iv_leaderboard_avatar1,
            R.id.iv_leaderboard_avatar2,
            R.id.iv_leaderboard_avatar3,
            R.id.iv_leaderboard_avatar4,
            R.id.iv_leaderboard_avatar5
    };

    /** Name TextView of each row, rank 1 to 5. */
    private final int[] nameIds = {
            R.id.tv_leaderboard_name1,
            R.id.tv_leaderboard_name2,
            R.id.tv_leaderboard_name3,
            R.id.tv_leaderboard_name4,
            R.id.tv_leaderboard_name5
    };

    /** Score TextView of each row, rank 1 to 5. */
    private final int[] scoreIds = {
            R.id.tv_leaderboard_score1,
            R.id.tv_leaderboard_score2,
            R.id.tv_leaderboard_score3,
            R.id.tv_leaderboard_score4,
            R.id.tv_leaderboard_score5
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Filled in every time the screen is shown, so new scores appear immediately.
        bindRows();
    }

    /**
     * Copies the sorted leaderboard into the five rows of the layout, blanking any row
     * that has no entry yet.
     */
    private void bindRows() {
        ArrayList<Player> topScores = Leaderboard.getInstance().getLeaderboard();

        for (int rank = 0; rank < ROW_COUNT; rank++) {
            ImageView avatar = findViewById(avatarIds[rank]);
            TextView name = findViewById(nameIds[rank]);
            TextView score = findViewById(scoreIds[rank]);

            if (rank < topScores.size()) {
                Player player = topScores.get(rank);
                avatar.setImageDrawable(player.getPlayerAvatar());
                name.setText(getString(R.string.scored_format, player.getPlayerName()));
                score.setText(String.valueOf(player.getPlayerScore()));
            } else {
                avatar.setImageDrawable(null);
                name.setText("");
                score.setText("");
            }
        }
    }
}
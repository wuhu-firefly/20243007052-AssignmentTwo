package com.example.assignmenttwo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Holds the five best scores for the session.
 *
 * <p>This is a Singleton: every Activity asks {@link #getInstance()} for the one shared
 * instance, so the scores survive while the user moves between GameActivity,
 * PlayerActivity and LeaderboardActivity. See the Leaderboard box in Appendix D.</p>
 */
public class Leaderboard {

    /** The single shared instance. */
    private static Leaderboard leaderboardInstance;

    /** All kept entries, always sorted from highest to lowest score. */
    private final ArrayList<Player> leaderboard;

    /** Only the best five scores are kept. */
    private static final int MAX_LEADERBOARD_SIZE = 5;

    /** Private so the only way to get a Leaderboard is through {@link #getInstance()}. */
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /**
     * @return the one shared leaderboard, created on first use
     */
    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a finished game to the leaderboard and trims the list back to five entries.
     *
     * @param newPlayer the player and score to add
     */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);

        // Highest score first; Collections.sort is stable, so equal scores keep the
        // order in which they were achieved.
        Collections.sort(leaderboard, new Comparator<Player>() {
            @Override
            public int compare(Player first, Player second) {
                return Integer.compare(second.getPlayerScore(), first.getPlayerScore());
            }
        });

        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    /**
     * @return the current entries, highest score first
     */
    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}
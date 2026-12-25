package com.example.assignmenttwo;

import android.graphics.drawable.Drawable;

/**
 * One saved leaderboard entry: who scored, with which avatar, and how many points.
 *
 * <p>Matches the Player box in the Appendix D class diagram. Instances are immutable
 * once created, which keeps the leaderboard simple to sort and to display.</p>
 */
public class Player {

    /** The name the player typed on PlayerActivity. */
    private String playerName;

    /** The mole avatar chosen on PlayerActivity. */
    private Drawable playerAvatar;

    /** The score reached in the finished game. */
    private int playerScore;

    /**
     * Creates a leaderboard entry.
     *
     * @param playerName   the player's name
     * @param playerAvatar the avatar the player picked
     * @param playerScore  the final score of the game
     */
    public Player(String playerName, Drawable playerAvatar, int playerScore) {
        this.playerName = playerName;
        this.playerAvatar = playerAvatar;
        this.playerScore = playerScore;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}
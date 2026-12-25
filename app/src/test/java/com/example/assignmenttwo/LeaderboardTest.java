package com.example.assignmenttwo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;

/**
 * Unit tests for the leaderboard rules: only the best five scores are kept, highest first.
 */
public class LeaderboardTest {

    /** Leaderboard is a Singleton, so each test starts from a clean instance. */
    @Before
    public void resetLeaderboard() throws Exception {
        Field instance = Leaderboard.class.getDeclaredField("leaderboardInstance");
        instance.setAccessible(true);
        instance.set(null, null);
    }

    @Test
    public void keepsOnlyTheFiveBestScores() {
        Leaderboard leaderboard = Leaderboard.getInstance();

        for (int score = 1; score <= 8; score++) {
            // The avatar is irrelevant to the ordering, so null keeps the test simple.
            leaderboard.updateLeaderboard(new Player("Player" + score, null, score));
        }

        ArrayList<Player> entries = leaderboard.getLeaderboard();
        assertEquals(5, entries.size());
        assertEquals(8, entries.get(0).getPlayerScore());
        assertEquals(4, entries.get(4).getPlayerScore());
    }

    @Test
    public void sortsScoresFromHighestToLowest() {
        Leaderboard leaderboard = Leaderboard.getInstance();
        leaderboard.updateLeaderboard(new Player("Judy", null, 3));
        leaderboard.updateLeaderboard(new Player("Mahnoor", null, 16));
        leaderboard.updateLeaderboard(new Player("Sam", null, 7));

        ArrayList<Player> entries = leaderboard.getLeaderboard();
        assertEquals("Mahnoor", entries.get(0).getPlayerName());
        assertEquals("Sam", entries.get(1).getPlayerName());
        assertEquals("Judy", entries.get(2).getPlayerName());
    }

    @Test
    public void dropsANewScoreThatIsNotGoodEnough() {
        Leaderboard leaderboard = Leaderboard.getInstance();
        for (int score = 10; score >= 6; score--) {
            leaderboard.updateLeaderboard(new Player("Player" + score, null, score));
        }
        leaderboard.updateLeaderboard(new Player("Late", null, 1));

        ArrayList<Player> entries = leaderboard.getLeaderboard();
        assertEquals(5, entries.size());
        // The five places are already taken by better scores, so "Late" never appears.
        assertEquals("Player6", entries.get(4).getPlayerName());
        for (Player player : entries) {
            assertNotEquals("Late", player.getPlayerName());
        }
    }
}
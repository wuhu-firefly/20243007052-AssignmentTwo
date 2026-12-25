package com.example.assignmenttwo;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * All of the Whack-a-Mole rules live here, so GameActivity only has to build the board
 * and hand it over.
 *
 * <p>The game uses two Android timers:</p>
 * <ul>
 *     <li>a {@link Handler} that pops a mole up, and back down, every
 *     {@link #MOLE_DISPLAY_TIME} milliseconds, and</li>
 *     <li>a {@link CountDownTimer} that runs the match for {@link #GAME_DURATION}
 *     milliseconds and then opens PlayerActivity.</li>
 * </ul>
 */
public class GameLogic {

    /** How long a mole is shown (and how long the empty gap lasts) in milliseconds. */
    private static final long MOLE_DISPLAY_TIME = 900L;

    /** Length of a match in milliseconds. */
    private static final long GAME_DURATION = 30000L;

    /** The countdown timer updates the time readout once a second. */
    private static final long TIMER_TICK = 1000L;

    /** Moles successfully whacked in this match. */
    private int currentScore;

    /** Whole seconds left in the match. */
    private int timeRemaining;

    /** Index of the hole that currently holds a mole, or -1 when all holes are empty. */
    private int currentMoleIndex;

    /** Runs {@link #moleRunnable} on the UI thread without blocking the app. */
    private final Handler moleHandler;

    /** The task that pops the next mole up. */
    private final Runnable moleRunnable;

    /** The 30 second match timer. */
    private CountDownTimer gameTimer;

    /** Chooses which hole the next mole appears in. */
    private final Random random;

    /** The nine holes on the board. */
    private final ArrayList<Mole> moles;

    /** Displays the current score. */
    private final TextView scoreText;

    /** Displays the time remaining. */
    private final TextView timerText;

    /** True from startGame() until the match ends. */
    private boolean isRunning;

    /** Used to start PlayerActivity when the match finishes. */
    private final Context context;

    /**
     * Builds the game logic and wires the nine board ImageViews up as moles.
     *
     * @param context   the Activity that owns the game
     * @param moleViews the nine board ImageViews, in board order
     * @param scoreText the TextView that shows the score
     * @param timerText the TextView that shows the time remaining
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreText = scoreText;
        this.timerText = timerText;
        this.random = new Random();
        this.moles = new ArrayList<>();
        this.currentMoleIndex = -1;
        this.moleHandler = new Handler(Looper.getMainLooper());

        // One task, re-posted every MOLE_DISPLAY_TIME: a mole goes down, the next one
        // comes up, and so on until the match ends.
        this.moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isRunning) {
                    return;
                }
                if (currentMoleIndex == -1) {
                    showMole(random.nextInt(moles.size()));
                } else {
                    hideMole();
                }
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };

        for (int index = 0; index < moleViews.size(); index++) {
            final Mole mole = new Mole(index, moleViews.get(index));
            moles.add(mole);
            mole.getImageView().setOnClickListener(view -> onMoleTapped(mole.getIndex()));
        }

        updateScoreText();
    }

    /**
     * Resets the score and time, then starts both timers.
     */
    public void startGame() {
        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / TIMER_TICK);
        currentMoleIndex = -1;
        isRunning = true;
        updateScoreText();
        timerText.setText(context.getString(R.string.timer_format, timeRemaining));
        startTimer();
        startMoleLoop();
    }

    /**
     * Runs the 30 second countdown and opens PlayerActivity when it reaches zero.
     */
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, TIMER_TICK) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / TIMER_TICK);
                timerText.setText(context.getString(R.string.timer_format, timeRemaining));
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerText.setText(context.getString(R.string.timer_format, 0));
                stopGame();

                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra(GameActivity.EXTRA_SCORE, currentScore);
                context.startActivity(intent);
            }
        };
        gameTimer.start();
    }

    /**
     * Starts the mole loop, so the first mole appears immediately.
     */
    public void startMoleLoop() {
        moleHandler.post(moleRunnable);
    }

    /**
     * Cancels any pending mole, which also ends the loop.
     */
    public void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
    }

    /**
     * Stops the match, used both when the timer runs out and when the user leaves.
     */
    public void stopGame() {
        isRunning = false;
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
        hideMole();
    }

    /**
     * Pops a mole out of the hole at {@code index}.
     *
     * @param index the hole to use, 0 to 8
     */
    public void showMole(int index) {
        if (index < 0 || index >= moles.size()) {
            return;
        }
        hideMole();
        Mole mole = moles.get(index);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);
        mole.setVisible(true);
        currentMoleIndex = index;
    }

    /**
     * Drops the visible mole back into its hole, if there is one.
     */
    public void hideMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moles.size()) {
            Mole mole = moles.get(currentMoleIndex);
            mole.getImageView().setImageResource(R.drawable.img_without_mole);
            mole.setVisible(false);
        }
        currentMoleIndex = -1;
    }

    /**
     * Refreshes the score readout.
     */
    public void updateScoreText() {
        scoreText.setText(context.getString(R.string.score_format, currentScore));
    }

    /**
     * Called when a hole is tapped: a point is scored only if that hole currently holds
     * a mole. (Needed to handle touch input; not shown on the UML diagram.)
     *
     * @param index the hole that was tapped
     */
    public void onMoleTapped(int index) {
        if (!isRunning || index != currentMoleIndex) {
            return;
        }
        if (moles.get(index).isVisible()) {
            currentScore++;
            updateScoreText();
            hideMole();
        }
    }
}
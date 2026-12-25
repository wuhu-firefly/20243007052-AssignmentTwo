package com.example.assignmenttwo;

import android.widget.ImageView;

/**
 * A single mole hole on the 3x3 board.
 *
 * <p>A Mole owns the {@link ImageView} that is used to draw it, so the game logic can
 * swap between the "hole" and the "mole" artwork without knowing anything about the
 * layout. The class mirrors the Mole box in the Appendix D class diagram.</p>
 */
public class Mole {

    /** Position of this hole on the board, 0 to 8, counting left to right, top to bottom. */
    private int index;

    /** The ImageView that draws this hole / mole. */
    private ImageView imageView;

    /** True while a mole is poking out of this hole. */
    private boolean isVisible;

    /**
     * Creates a mole hole.
     *
     * @param index     the position of the hole on the board
     * @param imageView the ImageView used to display it
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }
}
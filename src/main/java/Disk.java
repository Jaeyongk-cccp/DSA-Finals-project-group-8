import javafx.scene.paint.Color;

/**
 * Represents a disk in the Towers of Hanoi game.
 * Each disk has specific dimensions and a color, and can be compared to another disk for determining
    legal/illegal moves.
 *
 * @author KDX-Batch3
 * @author kavin-b492
 */
public class Disk implements Comparable<Disk> {
    private final int length;
    private static final int height = 50;
    private final Color color;

    /**
    * Makes a new Disk object with the set length, color, and constant height of 50 pixels.
    *
    * @param length the horizontal length of the disk in pixels
    * @param color the JavaFX color of the disk
    */
    public Disk(int length, Color color) {
      this.length = length;
      this.color = color;
    }

    /**
    * Returns the horizontal length of the disk in pixels.
    *
    * @return the length
    */
    public int getLength() {
        return length;
    }

    /**
    * Returns the vertical height of the disk in pixels.
    *
    * @return the height
    */
    public int getHeight() {
        return height;
    }

    /**
    * Returns the JavaFX color of the disk.
    *
    * @return the color
    */
    public Color getColor() {
        return color;
    }

    /**
    * Compares the horizontal length of the current disk (this) with that of another disk.
    *
    * @param other the disk to be compared with
    *
    * @return a negative integer if the other disk's length is larger, zero if it is the same,
        or a positive integer if this disk's length is larger
    */
    @Override
    public int compareTo(Disk other) {
        return Integer.compare(this.length, other.length);
    }
}
package main;

import javafx.scene.paint.Color;

public class Disk implements Comparable<Disk> {
    private final int length;
    private final int width = 50;
    private final Color color;

    public Disk(int length, Color color) {
      this.length = length;
      this.color = color;
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public Color getColor() {
        return color;
    }

    @Override
    public int compareTo(Disk other) {
        return Double.compare(this.length, other.length);
    }
}

import javafx.scene.paint.Color;

public class Disk implements Comparable<Disk> {
    private double length;
    private final double width = 100; // Make this some number
    private Color color;

    public Disk(double length, Color color) {
      this.length = length;
      this.color = color;
    }

    @Override
    public int compareTo(Disk other) {
        return Double.compare(this.length, other.length);
    }

    public double getLength() {
      return this.length;
    }

    public Color getColor() {
      return this.color;
    }
}
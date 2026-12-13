import javafx.scene.paint.Color;

public class Disk implements Comparable<Disk> {
    private final double length;
    private final double width = 100; // Make this some number
    private final Color color;

    public Disk(double length, Color color) {
      this.length = length;
      this.color = color;
    }

    @Override
    public int compareTo(Disk other) {
        return Double.compare(this.length, other.length);
    }
}
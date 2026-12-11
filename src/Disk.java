public class Disk implements Comparable {
  private double length;
  private final double width; // Make this some number
  private String color;

  public Disk(double length, String color) {
    this.length = length;
    this.color = color;
  }
  
  @Override
  public int compareTo(Disk other) {
    if (this.length > other.length) {
      return 1;
    } else if (this.length == other.length) {
      return 0;
    } else {
      return -1;
    }
  }

  public double getLength() {
    return this.length;
  }

  public String getColor() {
    return this.color;
  }
}

public class Disk {
  private double length;
  private final double width; // Make this some number
  private String color;

  public Disk(double length, String color) {
    this.length = length;
    this.color = color;
  }
  
  @Override
  public int compareTo(Disk other) {
    return (int) (this.length - other.length);
  }

  public double getLength() {
    return this.length;
  }

  public String getColor() {
    return this.color;
  }
}

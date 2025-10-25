package pertemuan19;

public class AdvanceCircle implements Geometry, Drawable{
    private double radius;
    private double centerX, centerY;
    private String color;


    public AdvanceCircle(double radius, double centerX, double centerY, String color) {
        this.radius = radius;
        this.centerX = centerX;
        this.centerY = centerY;
        this.color = color;
    }

    // Implementasi dari GeometryOperations
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public boolean isInside(double x, double y) {
        double distance = Math.sqrt(Math.pow(x - centerX, 2) + Math.pow(y - centerY, 2));
        return distance <= radius;
    }

    // Implementasi dari Drawable
    @Override
    public void draw() {
        System.out.println("Drawing " + color + " circle at (" + centerX + ", " + centerY +
                ") with radius: " + radius);
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String getColor() {
        return color;
    }

    // Getter untuk radius
    public double getRadius() { return radius; }
}

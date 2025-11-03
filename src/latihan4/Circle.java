public class Circle extends Shape {
    private double radius;
    private static final double PI = Math.PI;

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * PI * radius;
    }

    @Override
    public void scale(double factor) {
        if (factor > 0) {
            this.radius *= factor;
            System.out.println("-> " + super.getName() + " berhasil di-scale dengan factor: " + factor);
        } else {
            System.err.println("Scale factor harus positif.");
        }
    }
}
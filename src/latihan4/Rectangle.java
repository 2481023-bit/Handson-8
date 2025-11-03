public class Rectangle extends Shape {
    protected double length;
    protected double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        setDimensions(length, width);
    }

    protected void setDimensions(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }

    @Override
    public void scale(double factor) {
        if (factor > 0) {
            this.length *= factor;
            this.width *= factor;
            System.out.println("-> " + super.getName() + " berhasil di-scale dengan factor: " + factor);
        } else {
            System.err.println("Scale factor harus positif.");
        }
    }
}
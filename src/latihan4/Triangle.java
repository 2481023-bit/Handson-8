public class Triangle extends Shape {

    private double base;
    private double height;
    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle(double base, double height,
                    double sideA, double sideB, double sideC) {
        super("Triangle");
        this.base = base;
        this.height = height;
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }

    @Override
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public void scale(double factor) {
        if (factor > 0) {
            this.base *= factor;
            this.height *= factor;
            this.sideA *= factor;
            this.sideB *= factor;
            this.sideC *= factor;
            System.out.println("-> " + super.getName() + " berhasil di-scale dengan factor: " + factor);
        } else {
            System.err.println("Scale factor harus positif.");
        }
    }
}
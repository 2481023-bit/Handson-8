import java.util.Objects;

/**
 * Superclass abstrak yang mendefinisikan kontrak dasar
 * untuk semua bentuk geometri.
 */
public abstract class Shape {

    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    // Tiga method abstrak yang harus di-override
    public abstract double calculateArea();

    public abstract double calculatePerimeter();

    public abstract void scale(double factor);

    public void displayShapeInfo() {
        System.out.printf("%s: Luas = %.2f, Keliling = %.2f\n",
                this.name, calculateArea(), calculatePerimeter());
    }

    public static Shape getShapeWithMaxArea(Shape shape1, Shape shape2) {
        if (shape1.calculateArea() >= shape2.calculateArea()) {
            return shape1;
        } else {
            return shape2;
        }
    }

    public String getName() {
        return name;
    }
}
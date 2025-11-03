import java.util.ArrayList;
import java.util.List;

public class ShapeCalculatorSystem {

    public static double calculateTotalArea(List<Shape> shapes) {
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.calculateArea();
        }
        return totalArea;
    }

    public static void main(String[] args) {
        System.out.println("=== SHAPE CALCULATOR SYSTEM (OOP with Inheritance) ===\n");

        List<Shape> allShapes = new ArrayList<>();


        // --- Latihan 1: Create basic shapes (Circle, Rectangle, Triangle) ---
        System.out.println("--- Latihan 1: Bentuk Dasar ---");

        Circle initialCircle = new Circle(7);
        Rectangle rectangle = new Rectangle(10, 5);
        // Segitiga Siku-Siku: alas=6, tinggi=8, sisi=6, 8, 10
        Triangle triangle = new Triangle(6, 8, 6, 8, 10);

        // Tampilkan Info
        initialCircle.displayShapeInfo();
        rectangle.displayShapeInfo();
        triangle.displayShapeInfo();

        // Tambahkan SEMUA objek ke List
        allShapes.add(initialCircle);
        allShapes.add(rectangle);
        allShapes.add(triangle);

        System.out.println("\n" + "-".repeat(30));


        // --- Latihan 2: Square (special case of Rectangle) ---
        System.out.println("--- Latihan 2: Square (Inheritance dari Rectangle) ---");

        Square square = new Square(8);
        square.displayShapeInfo();

        allShapes.add(square);

        System.out.println("\n" + "-".repeat(30));


        // --- Latihan 3: Compare shapes ---
        System.out.println("--- Latihan 3: Perbandingan Area (Polymorphism) ---");

        Shape largest = Shape.getShapeWithMaxArea(initialCircle, square);

        System.out.printf("Shape yang dibandingkan: %s dan %s\n",
                initialCircle.getName(), square.getName());
        System.out.printf("**%s** memiliki area terbesar: **%.2f**\n",
                largest.getName(), largest.calculateArea());

        System.out.println("\n" + "-".repeat(30));


        // --- Latihan 4: Scale shapes ---
        System.out.println("--- Latihan 4: Scale Shapes ---");

        // Scale Circle dengan factor 2
        double originalCircleArea = initialCircle.calculateArea();
        System.out.printf("Original Circle area: %.2f\n", originalCircleArea);
        initialCircle.scale(2.0);
        System.out.printf("Scaled Circle area: %.2f\n", initialCircle.calculateArea());
        System.out.printf("Scale factor: %.1f\n", 2.0);

        System.out.println("---");

        // Scale Rectangle dengan factor 0.5
        double originalRectangleArea = rectangle.calculateArea();
        System.out.printf("Original Rectangle area: %.2f\n", originalRectangleArea);
        rectangle.scale(0.5);
        System.out.printf("Scaled Rectangle area: %.2f\n", rectangle.calculateArea());
        System.out.printf("Scale factor: %.1f\n", 0.5);

        System.out.println("\n" + "-".repeat(30));


        // --- Latihan 5: Total area calculator ---
        System.out.println("--- Latihan 5: Total Area Calculator ---");

        double totalArea = calculateTotalArea(allShapes);

        System.out.println("Bentuk yang termasuk:");
        for (Shape shape : allShapes) {
            System.out.printf("  - %s (Luas: %.2f)\n", shape.getName(), shape.calculateArea());
        }

        System.out.printf("\nTotal area dari semua shapes: **%.2f**\n", totalArea);

        System.out.println("\n=== PROGRAM SELESAI ===");
    }
}
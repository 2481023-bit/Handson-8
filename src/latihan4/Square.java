public class Square extends Rectangle {

    public Square(double side) {
        // Panggil constructor Rectangle dengan panjang dan lebar sama
        super(side, side);
        super.name = "Square";
    }

    @Override
    protected void setDimensions(double length, double width) {
        // Memaksa length dan width sama
        super.length = length;
        super.width = length;
    }

    @Override
    public void scale(double factor) {
        super.scale(factor);
    }
}
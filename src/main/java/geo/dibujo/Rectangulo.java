package geo.dibujo;

public class Rectangulo extends Figura{

    protected double width;
    protected double height;

    public Rectangulo(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }
}

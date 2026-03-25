package geo.dibujo;

public class Circulo extends Figura{

    protected double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double area() {
        return Math.PI * radio;
    }
}

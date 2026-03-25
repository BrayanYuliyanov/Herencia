package geo.dibujo;

public abstract class Figura implements IMovible {

    protected double x;
    protected double y;

    public abstract double area();

    @Override
    public void mover(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public String toString() {
        return String.format("(%.2f, %.2f)" + x + y);
    }
}

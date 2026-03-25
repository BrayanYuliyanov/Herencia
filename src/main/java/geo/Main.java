package geo;

import geo.dibujo.Circulo;
import geo.dibujo.Figura;
import geo.dibujo.Rectangulo;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        double area = 0;
        Set<Figura> figuras = new HashSet<>();

        figuras.add(new Circulo(4));
        figuras.add(new Circulo(9));

        figuras.add(new Rectangulo(4, 7));
        figuras.add(new Rectangulo(2, 24));

        double dx = 0;

        for (Figura figura : figuras) {
            area += figura.area();
            figura.mover(dx, 1);
            dx += 1;
        }

        System.out.println("Area: " + area);
    }
}

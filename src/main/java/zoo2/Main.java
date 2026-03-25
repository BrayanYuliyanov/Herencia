package zoo2;

import zoo2.jaula1.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
//        Animal animal = new Animal(); // No deja al ser abstracto

        Animal perro = new Perro();

        Animal gato = new Gato();

        Animal pez = new Pez();

        Animal pezV = new PezVolador();

        Animal pato = new Pato();

        List<Animal> list = List.of(perro, gato, pez, pezV, pato);
        Set<Animal> cjto = new HashSet<>(list);

        for (Animal animal : cjto) {
            animal.sonido();

            if (animal instanceof Perro) {
                ((Perro) animal).rascar();
            }

            if (animal instanceof Volador) {
                ((Volador) animal).volar();
            }
        }
    }
}

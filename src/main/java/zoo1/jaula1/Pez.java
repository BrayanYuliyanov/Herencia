package zoo1.jaula1;

public class Pez extends Animal {

    public Pez() {
        super("");
        System.out.println("--> Pez()");
    }

    public Pez(String nombre) {
        super(nombre);
    }

    public void nadar() {
        System.out.println(nombre + "Nadando");
    }
}

package zoo1.jaula1;

public class Perro extends Animal {

    public Perro() {
        super("perro");
        System.out.println("--> Perro()");
//        setNombre("Perro");
//        nombre = "perro";
    }

    public void ladrar() {
        System.out.println("Ladrar");
    }
}

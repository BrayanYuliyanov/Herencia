package zoo2.jaula1;

public class Perro extends Animal{

    @Override
    public void sonido() {
        System.out.println("Ladrar");
    }

    public void rascar() {
        System.out.println("Rascar");
    }
}

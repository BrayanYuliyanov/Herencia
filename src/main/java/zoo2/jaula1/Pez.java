package zoo2.jaula1;

public class Pez extends Animal implements Nadador{
    @Override
    public void sonido() {
        System.out.println("glu");
    }

    @Override
    public void nadar() {
        System.out.println("Nadando");
    }
}

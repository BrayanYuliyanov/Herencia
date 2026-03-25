package zoo2.jaula1;

public class Pato extends Animal implements Volador, Nadador {

    @Override
    public void sonido() {
        System.out.println("Cuack");
    }

    @Override
    public void volar() {
        System.out.println("Volando");
    }

    @Override
    public void nadar() {
        System.out.println("Nadar");
    }
}

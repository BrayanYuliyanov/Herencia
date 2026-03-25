package zoo2.jaula1;

public abstract class Animal {
    protected String nombre;

    public void comer() {
        System.out.println(nombre + "Comiendo");
    }

    public abstract void sonido();
}

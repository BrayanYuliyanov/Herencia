package zoo1.jaula1;

public class Animal {

    protected String nombre = "";

//    public Animal() {
//        System.out.println("--> Animal()");
//    }

        public Animal(String nombre) {
        System.out.println("--> Animal (nombre)");
        this.nombre = nombre;
    }

    public void comer() {
        System.out.println(nombre + "Comiendo");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

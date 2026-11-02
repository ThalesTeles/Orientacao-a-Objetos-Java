package modulo4_heranca_polimorfismo.heranca.exercicios;

public class Beta extends Alfa {

    private int n = marca("campo n de Beta");

    public Beta() {
        super(5);
        System.out.println("Beta()");
    }

    protected static int marca(String texto) {
        System.out.println(texto);
        return 1;
    }
}

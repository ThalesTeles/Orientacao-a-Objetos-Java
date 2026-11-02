package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

public class Acido extends Reagente {

    public String nome = "Acido";

    public static String familia() {
        return "A";
    }

    @Override
    public String identificar() {
        return "Acido";
    }
}

package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

public class Reagente {

    public String nome = "Reagente";

    public static String familia() {
        return "R";
    }

    public String identificar() {
        return "Reagente";
    }

    public String relatorio() {
        return nome + ":" + identificar();
    }
}

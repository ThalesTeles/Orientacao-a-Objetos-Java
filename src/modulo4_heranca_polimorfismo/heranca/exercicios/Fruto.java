package modulo4_heranca_polimorfismo.heranca.exercicios;

public class Fruto extends Semente {

    public Fruto() {
        this("padrão");
        System.out.println("Fruto()");
    }

    public Fruto(String variedade) {
        super(variedade.toUpperCase());
        System.out.println("Fruto(" + variedade + ")");
    }
}

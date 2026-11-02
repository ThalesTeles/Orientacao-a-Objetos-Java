package modulo4_heranca_polimorfismo.estatico.exercicios;

/** Fixação 6 (Guia 11): chamar método sobrescrevível no construtor. */
@SuppressWarnings("this-escape")
public class ExperimentoBase {

    public ExperimentoBase() {
        System.out.println("Base: " + descrever());
    }

    public String descrever() {
        return "experimento";
    }
}

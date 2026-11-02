package modulo5_abstracao.abstrata.exercicios;

/** Cumpre c(): nenhum método abstrato pendente, então pode ser concreta. */
public class TarefaABC extends TarefaAB {
    @Override
    public void c() {
        System.out.println("c");
    }
}

package modulo5_abstracao.abstrata.exercicios;

/** Cumpre também b() e continua abstrata: só c() está pendente. */
public abstract class TarefaAB extends TarefaA {
    @Override
    public void b() {
        System.out.println("b");
    }
}

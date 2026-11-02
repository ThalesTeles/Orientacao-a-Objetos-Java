import modulo5_abstracao.abstrata.exercicios.AvisoAtribuido;
import modulo5_abstracao.abstrata.exercicios.AvisoConstante;
import modulo5_abstracao.abstrata.exercicios.AvisoNormal;
import modulo5_abstracao.abstrata.exercicios.Cultura;
import modulo5_abstracao.abstrata.exercicios.Exame;
import modulo5_abstracao.abstrata.exercicios.Hemograma;
import modulo5_abstracao.abstrata.exercicios.Tarefa;
import modulo5_abstracao.abstrata.exercicios.TarefaABC;

// Guia 12, exercícios resolvidos 1 a 3.
void main() {
    System.out.println("--- Resolvido 1 ---");
    new AvisoNormal();
    new AvisoConstante();
    new AvisoAtribuido("ATENÇÃO");

    System.out.println("--- Resolvido 2 ---");
    Exame[] exames = {new Hemograma("Márcia Ramos"), new Cultura("Márcia Ramos", 3)};
    float total = 0;
    for (Exame exame : exames) {
        System.out.println(exame.resumo());
        total += exame.custo();
    }
    System.out.printf("Total: R$ %.2f%n", total);

    System.out.println("--- Resolvido 3 ---");
    Tarefa tarefa = new TarefaABC();
    tarefa.a();
    tarefa.b();
    tarefa.c();
}

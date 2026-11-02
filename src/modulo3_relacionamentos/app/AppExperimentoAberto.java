import modulo3_relacionamentos.composicao.ExperimentoAberto;
import modulo3_relacionamentos.composicao.Medicao;

// Guia 8, etapa 3: as duas brechas que desfazem a composição.
void main() {
    Medicao compartilhada = new Medicao(12.5);

    ExperimentoAberto a = new ExperimentoAberto("Experimento A", 3);
    ExperimentoAberto b = new ExperimentoAberto("Experimento B", 3);
    a.registrar(compartilhada);          // brecha 1: a mesma parte em dois todos
    b.registrar(compartilhada);
    System.out.println("Média de A: " + a.media());
    System.out.println("Média de B: " + b.media());

    a.getMedicao(0).corrigir(99.0);      // brecha 2: alteramos a parte por fora, via A
    System.out.println("Média de A: " + a.media());
    System.out.println("Média de B: " + b.media());
}

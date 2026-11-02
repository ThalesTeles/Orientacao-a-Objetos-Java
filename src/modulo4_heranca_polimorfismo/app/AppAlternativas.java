import modulo4_heranca_polimorfismo.heranca.exercicios.ContaEspecialCopia;
import modulo4_heranca_polimorfismo.heranca.exercicios.ContaEspecialPorComposicao;

void main() {
    ContaEspecialCopia copia = new ContaEspecialCopia("Márcia Ramos", 2002, 500.0f, 1000.0f);
    copia.depositar(200.0f);

    ContaEspecialPorComposicao composta = new ContaEspecialPorComposicao("Márcia Ramos", 2002, 500.0f, 1000.0f);
    composta.depositar(200.0f);
    System.out.println(composta.getSaldo() + " " + composta.getLimiteCredito());
}

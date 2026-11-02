import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaEspecial;

// ERRO INTENCIONAL (Guia 10): compila, porque o cast é entre tipos da mesma hierarquia, mas falha em execução,
// pois o objeto criado é uma ContaBancaria, e não uma ContaEspecial.
void main() {
    ContaBancaria conta = new ContaBancaria("Thales Teles", 1001, 500.0f);
    ContaEspecial especial = (ContaEspecial) conta;
    System.out.println(especial.getLimiteCredito());
}

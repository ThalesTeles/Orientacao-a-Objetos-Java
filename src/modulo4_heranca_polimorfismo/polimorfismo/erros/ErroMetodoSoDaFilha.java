import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaEspecial;

// ERRO INTENCIONAL (Guia 10): o tipo da VARIÁVEL decide o que pode ser chamado, mesmo que o objeto seja uma ContaEspecial.
void main() {
    ContaBancaria conta = new ContaEspecial("Márcia Ramos", 2002, 500.0f, 1000.0f);
    System.out.println(conta.getLimiteCredito());
}

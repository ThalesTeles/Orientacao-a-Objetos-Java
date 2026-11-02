import modulo4_heranca_polimorfismo.heranca.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.heranca.exercicios.ContaEspecialPorComposicao;

// ERRO INTENCIONAL (Guia 9): quem TEM uma ContaBancaria não É uma ContaBancaria.
void main() {
    ContaBancaria conta = new ContaEspecialPorComposicao("Márcia Ramos", 2002, 500.0f, 1000.0f);
}

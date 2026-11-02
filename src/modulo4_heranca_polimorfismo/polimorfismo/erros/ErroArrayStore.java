import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaEspecial;

// ERRO INTENCIONAL (Guia 10, extra): compila, porque ContaEspecial[] é um ContaBancaria[], mas o array
// conhece o tipo do seu elemento e recusa uma ContaBancaria em execução.
void main() {
    ContaBancaria[] contas = new ContaEspecial[1];
    contas[0] = new ContaBancaria("Thales Teles", 1001, 500.0f);
}

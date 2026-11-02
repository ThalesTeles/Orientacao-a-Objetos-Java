import modulo5_abstracao.conta.ContaBancaria;

// ERRO INTENCIONAL (Guia 12): classe abstract não pode ser instanciada.
void main() {
    ContaBancaria generica = new ContaBancaria("Ninguém", 0.0f);
}

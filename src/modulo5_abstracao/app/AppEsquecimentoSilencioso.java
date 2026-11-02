import modulo5_abstracao.abstrata.silencio.ContaEsquecida;

// Guia 12, etapa 3: sem método abstrato, o esquecimento passa pelo compilador e vira dinheiro perdido.
void main() {
    ContaEsquecida conta = new ContaEsquecida("Thales Teles", 500.0f);
    conta.cobrarTarifa();
    System.out.println("Saldo depois da tarifa: R$" + conta.getSaldo());
}

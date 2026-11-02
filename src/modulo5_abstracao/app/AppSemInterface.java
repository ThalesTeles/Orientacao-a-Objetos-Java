import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.seguro.SeguroDeVida;

// Guia 13, etapa 1: o que fazemos SEM interface (por isso ela existe).
// Tentativa 1: um método para cada classe. O Java aceita (sobrecarga não serve: ContaCorrente[] e SeguroDeVida[]
// são tipos diferentes), mas é preciso repetir o método a cada classe nova e não dá para misturar os dois em um array.
float tributosDasContas(ContaCorrente[] contas) {
    float total = 0;
    for (ContaCorrente conta : contas) {
        total += conta.getSaldo() * 0.01f;
    }
    return total;
}

float tributosDosSeguros(SeguroDeVida[] seguros) {
    float total = 0;
    for (SeguroDeVida seguro : seguros) {
        total += seguro.getValorApolice() * 0.0038f;
    }
    return total;
}

// Tentativa 2: um array de Object aceita tudo, mas o compilador não garante nada:
// o programador testa cada tipo, e uma classe nova passa em branco (nenhum erro, nenhum tributo).
float tributosDeTudo(Object[] itens) {
    float total = 0;
    for (Object item : itens) {
        if (item instanceof ContaCorrente conta) {
            total += conta.getSaldo() * 0.01f;
        } else if (item instanceof SeguroDeVida seguro) {
            total += seguro.getValorApolice() * 0.0038f;
        }
    }
    return total;
}

void main() {
    ContaCorrente[] contas = {new ContaCorrente("Thales Teles", 2000.0f), new ContaCorrente("Ana Lima", 500.0f)};
    SeguroDeVida[] seguros = {new SeguroDeVida("Márcia Ramos", 100000.0f)};

    System.out.printf("Tentativa 1: %.2f%n", tributosDasContas(contas) + tributosDosSeguros(seguros));

    Object[] tudo = {contas[0], seguros[0], contas[1], "uma String qualquer"};
    System.out.printf("Tentativa 2: %.2f%n", tributosDeTudo(tudo));
}

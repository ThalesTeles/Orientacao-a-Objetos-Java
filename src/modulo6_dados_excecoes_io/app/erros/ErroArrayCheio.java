import modulo6_dados_excecoes_io.colecoes.estoque.Produto;

// ERRO INTENCIONAL (Guia 15): compila, mas falha na execução. O array tem 3 posições (0, 1 e 2).
void main() {
    Produto[] estoque = new Produto[3];
    estoque[0] = new Produto(1, "Notebook", 3500.00);
    estoque[1] = new Produto(2, "Mouse sem fio", 120.00);
    estoque[2] = new Produto(3, "Teclado Mecânico", 250.00);
    estoque[3] = new Produto(4, "Monitor", 900.00);       // ArrayIndexOutOfBoundsException
}

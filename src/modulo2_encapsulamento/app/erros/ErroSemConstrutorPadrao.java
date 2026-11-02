import modulo2_encapsulamento.construtores.Estufa;

// ERRO INTENCIONAL (Guia 5): Estufa declara construtores com parâmetros, e por isso o compilador não cria o padrão.
void main() {
    Estufa e = new Estufa();
}

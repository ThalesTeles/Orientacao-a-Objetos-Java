import modulo3_relacionamentos.agregacao.Carro;

// Guia 8, etapa 1: o tem-um é uma referência, e a referência pode ser null.
void main() {
    Carro fantasma = new Carro("Fusca", null);
    fantasma.ligarCarro();
}

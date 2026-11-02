import modulo2_encapsulamento.exercicios.Semente;

// ERRO INTENCIONAL (Guia 5, extra): null serve tanto para String quanto para Semente.
void main() {
    Semente s = new Semente(null);
}

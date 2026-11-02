import modulo2_encapsulamento.classes_e_objetos.Planta;

// ERRO INTENCIONAL (Guia 4): compila, mas falha na execução (posições do array começam com null).
void main() {
    Planta[] canteiro = new Planta[3];
    canteiro[0].crescer(2);
}

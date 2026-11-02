import modulo2_encapsulamento.classes_e_objetos.Planta;

// ERRO INTENCIONAL (Guia 4): exercício de fixação 3; cada linha marcada com ERRO não compila.
void main() {
    Planta p = new Planta();
    p.nome = "Ipê";                 // linha 1: correta
    p.altura = 100;                 // linha 2: ERRO (o atributo se chama alturaCm)
    p.crescer();                    // linha 3: ERRO (falta o argumento)
    String s = p.descrever();       // linha 4: correta
    int n = p.descrever();          // linha 5: ERRO (String não cabe em int)
    Planta q = new Planta("Boldo"); // linha 6: ERRO (não há construtor com argumento)
}

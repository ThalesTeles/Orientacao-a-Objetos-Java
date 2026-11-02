import modulo2_encapsulamento.encapsulamento.Planta;

// ERRO INTENCIONAL (Guia 6, exercício de fixação 1): quais destas linhas o compilador aceita?
void main() {
    Planta p = new Planta("Ipê", 100);

    String a = p.getNome();       // linha 1
    String b = p.nome;            // linha 2
    p.setAlturaCm(5);             // linha 3
    double c = p.alturaCm;        // linha 4
    boolean d = p.alturaValida(3);// linha 5
    boolean e = p.regadaHoje;     // linha 6
    boolean f = p.isRegadaHoje(); // linha 7
}

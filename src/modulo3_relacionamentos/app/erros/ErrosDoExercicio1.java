import modulo3_relacionamentos.herbario.Curadoria;
import modulo3_relacionamentos.herbario.Duplicata;
import modulo3_relacionamentos.herbario.Exsicata;

// ERRO INTENCIONAL (Guia 7, exercício de fixação 1): código do pacote sem nome usando o herbario.
void main() {
    Exsicata e = new Exsicata("HST-020", "Opuntia ficus-indica", "Soledade, PB");
    String a = e.getCodigo();               // linha 1
    String b = e.local;                     // linha 2
    String c = e.rotulo();                  // linha 3
    e.registrarRevisao();                   // linha 4
    Curadoria k = new Curadoria("Ana");     // linha 5
    Duplicata d = new Duplicata("HST-020"); // linha 6
    int r = e.getRevisoes();                // linha 7
}

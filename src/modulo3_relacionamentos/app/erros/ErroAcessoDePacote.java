import modulo3_relacionamentos.herbario.Etiqueta;
import modulo3_relacionamentos.herbario.Exsicata;

// ERRO INTENCIONAL (Guia 7): membro e classe de acesso de pacote, usados de fora do pacote.
void main() {
    Exsicata ipe = new Exsicata("HST-001", "Handroanthus impetiginosus", "Campina Grande, PB");
    ipe.registrarRevisao();
    Etiqueta e = new Etiqueta("HST-001", "ipê");
}

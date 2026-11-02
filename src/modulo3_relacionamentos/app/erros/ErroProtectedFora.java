import modulo3_relacionamentos.herbario.Duplicata;
import modulo3_relacionamentos.herbario.Exsicata;

// ERRO INTENCIONAL (Guia 7): protected não é visto por código de outro pacote que não é subclasse.
void main() {
    Exsicata ipe = new Exsicata("HST-001", "Handroanthus impetiginosus", "Campina Grande, PB");
    System.out.println(ipe.local);
    System.out.println(ipe.rotulo());
    Duplicata d = new Duplicata("HST-001");
}

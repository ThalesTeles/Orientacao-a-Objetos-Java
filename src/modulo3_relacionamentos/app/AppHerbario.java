import modulo3_relacionamentos.herbario.Curadoria;
import modulo3_relacionamentos.herbario.Exsicata;

// Guia 7, etapas 1 a 3: uma classe em outro pacote, import e acesso de pacote.
void main() {
    Exsicata ipe = new Exsicata("HST-001", "Handroanthus impetiginosus", "Campina Grande, PB");
    System.out.println(ipe.descrever());

    Curadoria curadoria = new Curadoria("Curadora");
    curadoria.revisar(ipe);
    curadoria.revisar(ipe);
    System.out.println(ipe.descrever());
}

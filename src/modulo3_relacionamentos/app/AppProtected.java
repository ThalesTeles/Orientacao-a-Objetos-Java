import modulo3_relacionamentos.herbario.analise.DuplicataEnviada;
import modulo3_relacionamentos.herbario.analise.ExsicataComDna;

// Guia 7, etapa 4: protected usado por uma subclasse de outro pacote.
void main() {
    ExsicataComDna a = new ExsicataComDna("HST-002", "Mimosa pudica", "Areia, PB", "ATGC");
    ExsicataComDna b = new ExsicataComDna("HST-003", "Mimosa pudica", "Areia, PB", "ATGG");
    ExsicataComDna c = new ExsicataComDna("HST-004", "Mimosa pudica", "Lagoa Seca, PB", "ATGC");

    System.out.println(a.descreverComSequencia());
    System.out.println("a e b no mesmo local? " + a.mesmoLocal(b));
    System.out.println("a e c no mesmo local? " + a.mesmoLocal(c));

    DuplicataEnviada copia = new DuplicataEnviada("HST-002", "Herbário da UFPB");
    System.out.println(copia.descrever());
}

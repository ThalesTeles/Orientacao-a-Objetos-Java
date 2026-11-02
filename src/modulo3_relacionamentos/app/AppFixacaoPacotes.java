import modulo3_relacionamentos.herbario.Duplicata;
import modulo3_relacionamentos.herbario.Exsicata;
import modulo3_relacionamentos.herbario.analise.DuplicataEnviada;
import modulo3_relacionamentos.herbario.analise.ExsicataComDna;

// Guia 7, exercício de fixação 2: o nome de uma classe inclui o pacote.
void main() {
    Exsicata a = new Exsicata("HST-010", "Cereus jamacaru", "Cabaceiras, PB");
    ExsicataComDna b = new ExsicataComDna("HST-011", "Cereus jamacaru", "Cabaceiras, PB", "ATGC");
    Duplicata d = new DuplicataEnviada("HST-010", "Herbário da UFPB");

    System.out.println(a.getClass().getName());
    System.out.println(b.getClass().getPackageName());
    System.out.println(b.getClass().getSimpleName());
    System.out.println(d.getClass().getSuperclass().getName());
    System.out.println("[" + this.getClass().getPackageName() + "]");
    System.out.println(a.getClass().getPackageName().equals(b.getClass().getPackageName()));
}

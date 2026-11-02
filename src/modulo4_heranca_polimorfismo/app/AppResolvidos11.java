import modulo4_heranca_polimorfismo.estatico.exercicios.Laboratorio;
import modulo4_heranca_polimorfismo.estatico.exercicios.Lote;

// Guia 11, exercícios resolvidos 1 e 3.
void main() {
    System.out.println("--- Resolvido 1");
    Lote l1 = new Lote();
    Lote l2 = new Lote(3);
    Lote l3 = new Lote();
    System.out.println(l1.getId() + " " + l2.getId() + " " + l3.getId());
    System.out.println("criados = " + Lote.getCriados() + ", proximo = " + Lote.getProximo());

    System.out.println("--- Resolvido 3");
    Laboratorio genetica = new Laboratorio("Genética Vegetal", 1998);
    Laboratorio solos = new Laboratorio("Análise de Solos", 2007);
    int admitidos = 0;
    for (int i = 0; i < 13; i++) {
        if (genetica.admitir()) {
            admitidos++;
        }
    }
    solos.admitir();
    System.out.println("admitidos em " + genetica.getCodigo() + ": " + admitidos + " de 13 tentativas");
    System.out.println(genetica);
    System.out.println(solos);
    System.out.println("laboratórios existentes: " + Laboratorio.getExistentes());
    System.out.println("capacidade: " + Laboratorio.CAPACIDADE_MAXIMA);
}

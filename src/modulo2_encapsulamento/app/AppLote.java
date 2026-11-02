import modulo2_encapsulamento.construtores.Lote;

// Guia 5, resolvido 2: a ordem de execução com construtores encadeados.
void main() {
    System.out.println("new Lote(\"L-7\"):");
    Lote lote = new Lote("L-7");
    System.out.println(lote.descrever());
}

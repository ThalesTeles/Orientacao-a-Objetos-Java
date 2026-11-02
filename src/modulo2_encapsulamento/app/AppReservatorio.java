import modulo2_encapsulamento.exercicios.Reservatorio;

// Guia 6, exercício resolvido 1: invariante entre dois atributos.
void main() {
    Reservatorio r = new Reservatorio(100);
    System.out.println(r.descrever());

    System.out.println("encher(60): " + r.encher(60) + " -> " + r.descrever());
    System.out.println("encher(50): " + r.encher(50) + " -> " + r.descrever());
    System.out.println("setCapacidadeL(40): " + r.setCapacidadeL(40) + " -> " + r.descrever());
    System.out.println("setCapacidadeL(80): " + r.setCapacidadeL(80) + " -> " + r.descrever());
    System.out.println("retirar(70): " + r.retirar(70) + " -> " + r.descrever());
}

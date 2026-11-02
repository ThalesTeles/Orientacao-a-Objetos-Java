import modulo2_encapsulamento.exercicios.Solucao;

// Guia 5, resolvido 1: dois construtores encadeados para a classe Solucao.
void main() {
    Solucao s1 = new Solucao("S-01", 200, 1000);
    Solucao agua = new Solucao("H2O", 500);
    System.out.println(s1.descrever());
    System.out.println(agua.descrever());
}

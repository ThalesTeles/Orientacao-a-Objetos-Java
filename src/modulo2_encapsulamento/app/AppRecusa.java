import modulo2_encapsulamento.encapsulamento.PoliticasDeAltura;

// Guia 6, etapa 3: recusar com exceção. O programa termina com a mensagem da JVM (capturar a exceção é o Guia 17).
void main() {
    PoliticasDeAltura p = new PoliticasDeAltura();
    p.recusar(30);
    System.out.println("altura: " + p.getAlturaCm());
    p.recusar(-5);
    System.out.println("esta linha não é executada");
}

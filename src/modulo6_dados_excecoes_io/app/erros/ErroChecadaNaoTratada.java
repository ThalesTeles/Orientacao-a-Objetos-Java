// ERRO INTENCIONAL (Guia 17): exceção verificada que nem é tratada nem declarada.
// Não compila: unreported exception InterruptedException; must be caught or declared to be thrown.
void main() {
    System.out.println("dormindo...");
    Thread.sleep(100);
}

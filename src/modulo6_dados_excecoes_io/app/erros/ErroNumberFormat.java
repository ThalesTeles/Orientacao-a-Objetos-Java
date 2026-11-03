// ERRO INTENCIONAL (Guia 17): converter um texto que não é número.
void main() {
    String entrada = "doze";
    int quantidade = Integer.parseInt(entrada);           // NumberFormatException
    System.out.println(quantidade);
}

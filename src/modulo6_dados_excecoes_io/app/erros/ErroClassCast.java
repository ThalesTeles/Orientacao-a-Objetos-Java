// ERRO INTENCIONAL (Guia 17): conversão (cast) para um tipo que o objeto não é.
void main() {
    Object algo = "texto";
    Integer numero = (Integer) algo;                      // ClassCastException
    System.out.println(numero);
}

// ERRO INTENCIONAL (Guia 17): chamar método em referência null.
void main() {
    String nome = null;
    System.out.println("antes");
    System.out.println(nome.length());                    // NullPointerException
}

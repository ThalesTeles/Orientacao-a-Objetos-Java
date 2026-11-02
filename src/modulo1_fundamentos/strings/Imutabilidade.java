// Guia 3: Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)
void main() {
    String m = "Maria";
    m.toUpperCase();                  // cria "MARIA", que ninguém guarda
    System.out.println(m);            // Maria
    m = m.toUpperCase();              // agora m aponta para o novo texto
    System.out.println(m);            // MARIA
}

// Guia 3: Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)
void main() {
    String nome = null;
    System.out.println(nome);                 // null
    System.out.println("Oi, " + nome);        // Oi, null
    System.out.println(nome == null);         // true
    System.out.println(nome != null && nome.length() > 3);   // false, sem erro
    System.out.println("Ana".equals(nome));   // false, sem erro
    System.out.println(nome.length());        // lança NullPointerException
}

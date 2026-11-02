// Guia 3: Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)
void main() {
    String x = "ola";
    String y = "ola";
    String z = new String("ola");
    Scanner in = new Scanner("ola\n");           // simula a digitação de "ola"
    String lido = in.nextLine();

    System.out.println(x == y);            // true
    System.out.println(x == z);            // false
    System.out.println(x.equals(z));       // true
    System.out.println(x == lido);         // false
    System.out.println(x.equals(lido));    // true
}

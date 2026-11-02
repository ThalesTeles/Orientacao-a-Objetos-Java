// Guia 3: Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)
void main() {
    Integer a = 127, b = 127, c = 128, d = 128;
    System.out.println(a == b);            // true  (objetos reaproveitados)
    System.out.println(c == d);            // false (dois objetos diferentes)
    System.out.println(c.equals(d));       // true
    System.out.println(c == 128);          // true  (o Integer é desempacotado)

    Integer n = null;
    int k = n;                             // NullPointerException
}

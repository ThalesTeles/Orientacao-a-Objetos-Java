// Guia 3: Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)
void main() {
    int p = 5;
    Integer q = p;                  // empacotamento automático (autoboxing)
    int r = q + 1;                  // desempacotamento automático
    System.out.println(q + " " + r);                          // 5 6

    Integer x = Integer.valueOf("42");
    int y = Integer.parseInt("42");
    double d = Double.parseDouble("3.5");
    System.out.println(x + y + " " + d);                      // 84 3.5
    System.out.println(Integer.toString(255, 2) + " " + Integer.toHexString(255));   // 11111111 ff
    System.out.println(Integer.compare(3, 5));                // -1
    Integer.parseInt("abc");                                  // NumberFormatException
}

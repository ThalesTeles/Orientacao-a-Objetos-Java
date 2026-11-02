// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
void main() {
    int i = 10;
    double d = i;                 // ampliação: automática
    int j = (int) 3.99;           // estreitamento: o cast descarta a parte decimal
    byte b = (byte) 200;          // 200 não cabe em byte
    long grande = 3_000_000_000L;
    int cortado = (int) grande;
    System.out.println(d + " " + j + " " + b + " " + cortado);
}

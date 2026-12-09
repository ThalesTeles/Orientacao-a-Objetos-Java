// Guia 3: Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)
void main() {
    String r = "";
    for (int i = 0; i < 3; i++) {
        r += i;                       // cria uma String nova a cada volta
    }
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < 3; i++) {
        sb.append(i).append(',');     // altera o mesmo objeto
    }
    System.out.println(r + " " + sb.toString());   // 012 0,1,2,
}

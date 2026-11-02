// Guia 3: Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)
void main() {
    String s = "Maria Clara";
    System.out.println(s.length() + " " + s.charAt(0) + " " + s.substring(1, 3));    // 11 M ar
    System.out.println("a".compareTo("b") + " " + "b".compareTo("a"));              // -1 1
    System.out.println(Arrays.toString("a,b,,c".split(",")));                       // [a, b, , c]
    System.out.println("ab".repeat(3) + " " + String.join("-", "a", "b", "c"));      // ababab a-b-c
}

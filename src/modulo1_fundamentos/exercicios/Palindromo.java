// Guia 3: Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)
boolean palindromo(String s) {
    String t = s.toLowerCase();
    int n = t.length();
    for (int i = 0; i < n / 2; i++) {
        if (t.charAt(i) != t.charAt(n - 1 - i)) {
            return false;
        }
    }
    return true;
}

void main() {
    System.out.println(palindromo("Ovo"));      // true
    System.out.println(palindromo("Arara"));    // true
    System.out.println(palindromo("Java"));     // false
    System.out.println(palindromo(""));         // true
}

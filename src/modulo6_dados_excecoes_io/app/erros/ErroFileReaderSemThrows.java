import java.io.BufferedReader;
import java.io.FileReader;

// ERRO INTENCIONAL (Guia 18): FileNotFoundException é verificada (Fixação 2, item a).
// Não compila: unreported exception FileNotFoundException; must be caught or declared to be thrown.
void main() {
    BufferedReader leitor = new BufferedReader(new FileReader("contas.txt"));
    System.out.println(leitor);
}

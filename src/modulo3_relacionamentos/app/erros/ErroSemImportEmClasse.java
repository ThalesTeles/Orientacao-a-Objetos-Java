// ERRO INTENCIONAL (Guia 7): em classe comum, Scanner (de java.util) precisa de import.
public class ErroSemImportEmClasse {

    void main() {
        Scanner teclado = new Scanner("Ipê 100");
        System.out.println(teclado.next());
    }
}

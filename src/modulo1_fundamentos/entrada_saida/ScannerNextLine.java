// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
void main() {
    Scanner in = new Scanner(System.in);
    System.out.print("Idade: ");
    int idade = in.nextInt();
    System.out.print("Nome: ");
    String nome = in.nextLine();
    System.out.println("[" + nome + "] " + idade);
}

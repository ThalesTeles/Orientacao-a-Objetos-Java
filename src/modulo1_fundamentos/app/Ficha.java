// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
void main() {
    Scanner entrada = new Scanner(System.in);

    System.out.print("Nome: ");
    String nome = entrada.nextLine();
    System.out.print("Idade: ");
    int idade = entrada.nextInt();
    System.out.print("Nota 1: ");
    double nota1 = entrada.nextDouble();
    System.out.print("Nota 2: ");
    double nota2 = entrada.nextDouble();

    double media = (nota1 + nota2) / 2;
    boolean maiorDeIdade = idade >= 18;
    boolean aprovado = media >= 7;

    System.out.println();
    System.out.println("Aluno:       " + nome);
    System.out.println("Idade:       " + idade);
    System.out.printf("Média:       %.2f%n", media);
    System.out.println("Maior idade: " + maiorDeIdade);
    System.out.println("Aprovado:    " + aprovado);
    entrada.close();
}

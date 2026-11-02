import modulo2_encapsulamento.exercicios.Semente;

// Guia 5, extra: construtor de cópia × duas variáveis para o mesmo objeto.
void main() {
    Semente original = new Semente("ipê-roxo", 80);
    Semente alias = original;
    Semente copia = new Semente(original);

    original.testarGerminacao(60);
    System.out.println(original.descrever());
    System.out.println(alias.descrever());
    System.out.println(copia.descrever());
}

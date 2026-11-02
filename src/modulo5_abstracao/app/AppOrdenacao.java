import java.util.Arrays;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo5_abstracao.exercicios.Aluno;
import modulo5_abstracao.exercicios.Base;
import modulo5_abstracao.exercicios.Filha;

// Guia 14: exercícios resolvidos.
ContaBancaria maiorSaldo(ContaBancaria[] contas) {
    ContaBancaria maior = contas[0];
    for (int i = 1; i < contas.length; i++) {          // n - 1 comparações
        if (contas[i].compareTo(maior) > 0) {
            maior = contas[i];
        }
    }
    return maior;
}

void main() {
    // Resolvido 1: desempate pelo nome
    Aluno[] turma = {new Aluno("Márcia", 9.0f), new Aluno("Ana", 7.5f), new Aluno("Beto", 9.0f)};
    Arrays.sort(turma);
    System.out.println(Arrays.toString(turma));

    // Resolvido 3: o maior elemento usando só compareTo
    ContaBancaria[] contas = {
        new ContaCorrente("Ana Lima", 700.0f),
        new ContaEspecial("Márcia Ramos", 150.0f, 1000.0f),
        new ContaCorrente("Thales Teles", 2000.0f)
    };
    System.out.println(maiorSaldo(contas));

    // Resolvido 2: o erro de subtrair e converter para int
    float x = 10.0f, y = 10.5f;
    System.out.println((int) (x - y));               // 0: engana o compareTo
    System.out.println(Float.compare(x, y));         // -1: correto

    // A classe vence o default
    System.out.println(new Filha().descricao());
    Base b = new Filha();
    System.out.println(b.descricao());
}

// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
double[] lerNotas(Scanner entrada, int n) {
    double[] v = new double[n];
    for (int i = 0; i < n; i++) {
        System.out.print("Nota do aluno " + (i + 1) + ": ");
        v[i] = entrada.nextDouble();
    }
    return v;
}

double media(double[] v) {
    double soma = 0;
    for (double x : v) {
        soma += x;
    }
    return soma / v.length;
}

int posicaoDoMaior(double[] v) {
    int pos = 0;
    for (int i = 1; i < v.length; i++) {
        if (v[i] > v[pos]) {
            pos = i;
        }
    }
    return pos;
}

int contarAcima(double[] v, double limite) {
    int cont = 0;
    for (double x : v) {
        if (x > limite) {
            cont++;
        }
    }
    return cont;
}

double[] ordenada(double[] v) {
    double[] copia = Arrays.copyOf(v, v.length);
    Arrays.sort(copia);
    return copia;
}

void main() {
    Scanner entrada = new Scanner(System.in);
    entrada.useLocale(Locale.US);

    System.out.print("Quantidade de alunos: ");
    int n = entrada.nextInt();
    double[] notas = lerNotas(entrada, n);

    double m = media(notas);
    int pos = posicaoDoMaior(notas);

    System.out.println();
    System.out.printf("Média da turma:  %.2f%n", m);
    System.out.printf("Maior nota:      %.1f (aluno %d)%n", notas[pos], pos + 1);
    System.out.println("Acima da média:  " + contarAcima(notas, m));
    System.out.println("Notas na ordem:  " + Arrays.toString(notas));
    System.out.println("Notas ordenadas: " + Arrays.toString(ordenada(notas)));
}

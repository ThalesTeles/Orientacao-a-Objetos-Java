// Guia 3: Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)
int posicaoDe(String[] nomes, String procurado) {
    for (int i = 0; i < nomes.length; i++) {
        if (nomes[i] != null && nomes[i].equalsIgnoreCase(procurado)) {
            return i;
        }
    }
    return -1;
}

int contarVagas(String[] nomes) {
    int vagas = 0;
    for (String nome : nomes) {
        if (nome == null) {
            vagas++;
        }
    }
    return vagas;
}

void main() {
    Scanner entrada = new Scanner(System.in);

    System.out.print("Capacidade da turma: ");
    int capacidade = Integer.parseInt(entrada.nextLine().trim());
    String[] lista = new String[capacidade];

    for (int i = 0; i < lista.length; i++) {
        System.out.print("Nome " + (i + 1) + " (vazio para parar): ");
        String nome = entrada.nextLine().trim();
        if (nome.isEmpty()) {
            break;
        }
        lista[i] = nome;
    }

    System.out.println();
    for (int i = 0; i < lista.length; i++) {
        System.out.println((i + 1) + ". " + (lista[i] == null ? "(vago)" : lista[i]));
    }
    System.out.println("Vagas livres: " + contarVagas(lista));

    System.out.print("Buscar: ");
    String busca = entrada.nextLine().trim();
    int pos = posicaoDe(lista, busca);
    if (pos == -1) {
        System.out.println(busca + " não está na lista");
    } else {
        System.out.println(lista[pos] + " está na posição " + (pos + 1));
    }
}

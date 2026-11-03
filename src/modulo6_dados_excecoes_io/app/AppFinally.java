// Guia 17, etapa 4: o bloco finally.
void cenario(int caso) {
    System.out.println("cenário " + caso);
    try {
        System.out.println("  try: início");
        if (caso == 1) {
            throw new IllegalStateException("falha no cenário 1");
        }
        if (caso == 2) {
            throw new UnsupportedOperationException("falha no cenário 2");
        }
        System.out.println("  try: fim");
    } catch (IllegalStateException e) {
        System.out.println("  catch: " + e.getMessage());
    } finally {
        System.out.println("  finally");
    }
    System.out.println("  depois do try");
}

int retornoNoTry() {
    try {
        return 1;
    } finally {
        System.out.println("  finally roda antes de o método devolver");
    }
}

int variavelNoTry() {
    int x = 1;
    try {
        return x;                     // o valor 1 já foi guardado para devolver
    } finally {
        x = 99;                       // não muda o que será devolvido
        System.out.println("  finally mudou x para " + x);
    }
}

// ARMADILHA: um return no finally descarta o return do try e engole qualquer exceção em andamento.
@SuppressWarnings("finally")          // sem isto, javac -Xlint:all avisa [finally]; o aviso é o ponto do exemplo
int returnNoFinally() {
    try {
        throw new IllegalStateException("some sem deixar rastro");
    } finally {
        return 2;
    }
}

void main() {
    cenario(0);
    cenario(1);
    try {
        cenario(2);
    } catch (UnsupportedOperationException e) {
        System.out.println("main recebeu: " + e.getMessage());
    }
    System.out.println("retornoNoTry() = " + retornoNoTry());
    System.out.println("variavelNoTry() = " + variavelNoTry());
    System.out.println("returnNoFinally() = " + returnNoFinally());
}

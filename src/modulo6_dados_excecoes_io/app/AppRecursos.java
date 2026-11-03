import java.util.Scanner;
import modulo6_dados_excecoes_io.excecoes.recursos.Recurso;

// Guia 17, etapa 4: try-with-resources no lugar de try/finally.
void manual() {
    System.out.println("--- try/finally escrito à mão");
    Recurso r = new Recurso("A");
    try {
        r.usar(false);
    } finally {
        r.close();
    }
}

void main() {
    manual();

    System.out.println("--- try-with-resources");
    try (Recurso a = new Recurso("A")) {
        a.usar(false);
    }

    System.out.println("--- falha no uso: o recurso é fechado mesmo assim");
    try (Recurso a = new Recurso("A")) {
        a.usar(true);
    } catch (IllegalStateException e) {
        System.out.println("capturada: " + e.getMessage());
    }

    System.out.println("--- dois recursos: fecham na ordem inversa");
    try (Recurso a = new Recurso("A"); Recurso b = new Recurso("B")) {
        a.usar(false);
        b.usar(false);
    }

    System.out.println("--- falha no uso E falha ao fechar: a segunda fica suprimida");
    try (Recurso a = new Recurso("A", true)) {
        a.usar(true);
    } catch (IllegalStateException e) {
        System.out.println("principal: " + e.getMessage());
        for (Throwable suprimida : e.getSuppressed()) {
            System.out.println("suprimida: " + suprimida.getMessage());
        }
    }

    System.out.println("--- Scanner também é AutoCloseable");
    try (Scanner leitor = new Scanner("12 34")) {
        System.out.println("soma = " + (leitor.nextInt() + leitor.nextInt()));
    }
}

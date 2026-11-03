import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import java.util.Scanner;
import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.exercicios.Entrada;
import modulo6_dados_excecoes_io.excecoes.exercicios.LeitorRuim;
import modulo6_dados_excecoes_io.excecoes.exercicios.Matematica;
import modulo6_dados_excecoes_io.excecoes.exercicios.almoxarifado.Almoxarifado;
import modulo6_dados_excecoes_io.excecoes.exercicios.almoxarifado.AlmoxarifadoException;
import modulo6_dados_excecoes_io.excecoes.exercicios.almoxarifado.QuantidadeInsuficienteException;

// Guia 17: exercícios de fixação.

String classificar(Class<? extends Throwable> tipo) {
    if (Error.class.isAssignableFrom(tipo)) {
        return "Error";
    }
    return RuntimeException.class.isAssignableFrom(tipo) ? "não verificada" : "verificada";
}

void a(int n) {
    try {
        System.out.println("a1");
        b(n);
        System.out.println("a2");
    } catch (IllegalStateException e) {
        System.out.println("a catch " + e.getMessage());
    } finally {
        System.out.println("a fin");
    }
}

void b(int n) {
    try {
        System.out.println("b1");
        if (n > 0) {
            throw new IllegalStateException("n=" + n);
        }
        System.out.println("b2");
    } finally {
        System.out.println("b fin");
    }
}

void main() {
    System.out.println("--- Fixação 1");
    for (Class<? extends Throwable> tipo : java.util.List.of(IOException.class, NullPointerException.class,
            InterruptedException.class, NumberFormatException.class, StackOverflowError.class,
            FileNotFoundException.class, ConcurrentModificationException.class, NoSuchElementException.class)) {
        System.out.println(tipo.getSimpleName() + ": " + classificar(tipo));
    }

    System.out.println("--- Fixação 2");
    double d = 5.0 / 0;
    System.out.println("(c) 5.0 / 0 = " + d);
    try {
        int[] v = new int[-1];
        System.out.println(v.length);
    } catch (NegativeArraySizeException e) {
        System.out.println("(d) " + e);
    }
    try {
        System.out.println("abc".substring(5));
    } catch (StringIndexOutOfBoundsException e) {
        System.out.println("(e) " + e);
    }
    try {
        Object o = "x";
        Integer i = (Integer) o;
        System.out.println(i);
    } catch (ClassCastException e) {
        System.out.println("(b) ClassCastException");
    }

    System.out.println("--- Fixação 3");
    a(0);
    System.out.println("...");
    a(1);

    System.out.println("--- Fixação 4");
    LeitorRuim ruim = new LeitorRuim();
    System.out.println("lerQuantidade(\"doze\") = " + ruim.lerQuantidade("doze"));
    System.out.println("media(vazio) = " + ruim.media(new int[0]));
    try {
        ruim.converter("x");
    } catch (RuntimeException e) {
        System.out.println("converter: " + e.getMessage() + " | causa = " + e.getCause());
    }

    System.out.println("--- Fixação 5");
    for (int n : new int[] {0, 5, 12}) {
        System.out.println(n + "! = " + Matematica.fatorial(n));
    }
    for (int n : new int[] {13, -1}) {
        try {
            System.out.println(Matematica.fatorial(n));
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println(n + "! -> " + e);
        }
    }
    System.out.println("2^31 - 1 = " + Integer.MAX_VALUE + "; 12! = 479001600; 13! = 6227020800");
    try {
        Matematica.raiz(-4.0);
    } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
    }

    System.out.println("--- Fixação 6");
    int valor = Entrada.lerInteiro(new Scanner("dez\n150\n-3\n42\n"), 1, 100);
    System.out.println("valor = " + valor);

    System.out.println("--- Fixação 7");
    Almoxarifado almox = new Almoxarifado();
    almox.guardar("placa de Petri", 20);
    String[][] pedidos = {{"placa de Petri", "8"}, {"placa de Petri", "30"}, {"pipeta", "1"}};
    for (String[] pedido : pedidos) {
        try {
            almox.retirar(pedido[0], Integer.parseInt(pedido[1]));
            System.out.println("retirou " + pedido[1] + " de " + pedido[0] + "; restam " + almox.quantidade(pedido[0]));
        } catch (QuantidadeInsuficienteException e) {
            System.out.println("recusado: " + e.getMessage() + " (disponível: " + e.getDisponivel() + ")");
        } catch (AlmoxarifadoException e) {
            System.out.println("recusado: " + e.getMessage());
        }
    }

    System.out.println("--- Fixação 8");
    ContaSegura conta = null;
    try {
        conta = new ContaSegura("", 100.0);
    } catch (IllegalArgumentException e) {
        System.out.println("construtor falhou: " + e.getMessage());
    }
    System.out.println("conta = " + conta);
    ContaSegura valida = new ContaSegura("Ana Lima", 100.0);
    System.out.println("próxima conta válida recebeu o número " + valida.getNumero());
}

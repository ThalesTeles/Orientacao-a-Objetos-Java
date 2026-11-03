import java.util.Objects;

// Guia 17: extras (assert, validação com Objects e manipulador global de exceções).
int dividirPositivos(int a, int b) {
    assert b != 0 : "pré-condição violada: b = 0";
    return a / b;
}

void main() {
    System.out.println("--- assert");
    try {
        System.out.println(dividirPositivos(10, 0));
    } catch (AssertionError e) {
        System.out.println("AssertionError: " + e.getMessage());
    } catch (ArithmeticException e) {
        System.out.println("sem -ea, o assert não roda: " + e.getMessage());
    }

    System.out.println("--- Objects.requireNonNull e Objects.checkIndex");
    try {
        Objects.requireNonNull(null, "o titular não pode ser nulo");
    } catch (NullPointerException e) {
        System.out.println(e);
    }
    try {
        Objects.checkIndex(3, 3);
    } catch (IndexOutOfBoundsException e) {
        System.out.println(e);
    }

    System.out.println("--- manipulador global");
    Thread.setDefaultUncaughtExceptionHandler((fio, erro) ->
        System.out.println("[registro] fio " + fio.getName() + " morreu por " + erro));
    throw new IllegalStateException("ninguém tratou");
}

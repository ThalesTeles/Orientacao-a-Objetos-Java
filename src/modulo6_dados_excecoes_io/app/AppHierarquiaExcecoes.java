import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.List;

// Guia 17, etapa 2: a hierarquia de Throwable e a classificação em verificada ou não verificada.
String cadeia(Class<?> tipo) {
    StringBuilder texto = new StringBuilder(tipo.getSimpleName());
    for (Class<?> pai = tipo.getSuperclass(); pai != null; pai = pai.getSuperclass()) {
        texto.append(" -> ").append(pai.getSimpleName());
    }
    return texto.toString();
}

String classificar(Class<? extends Throwable> tipo) {
    if (Error.class.isAssignableFrom(tipo)) {
        return "Error (não verificada)";
    }
    if (RuntimeException.class.isAssignableFrom(tipo)) {
        return "RuntimeException (não verificada)";
    }
    return "verificada";
}

void main() {
    List<Class<? extends Throwable>> tipos = List.of(
        ArithmeticException.class, NullPointerException.class, ArrayIndexOutOfBoundsException.class,
        NumberFormatException.class, InputMismatchException.class, IOException.class,
        FileNotFoundException.class, InterruptedException.class, StackOverflowError.class,
        OutOfMemoryError.class, Exception.class);
    for (Class<? extends Throwable> tipo : tipos) {
        System.out.println(cadeia(tipo));
        System.out.println("    " + classificar(tipo));
    }
}

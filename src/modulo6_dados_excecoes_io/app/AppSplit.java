import java.util.Arrays;

// Guia 18, etapa 4: String.split e as armadilhas dos campos vazios e dos caracteres especiais.
void mostrar(String rotulo, String[] partes) {
    System.out.println(rotulo + " -> " + partes.length + " " + Arrays.toString(partes));
}

void main() {
    mostrar("ESPECIAL;Ana Lima;200.0;500.0 .split(\";\")", "ESPECIAL;Ana Lima;200.0;500.0".split(";"));
    mostrar("CORRENTE;Beto;  .split(\";\")        ", "CORRENTE;Beto;".split(";"));
    mostrar("CORRENTE;Beto;  .split(\";\", -1)    ", "CORRENTE;Beto;".split(";", -1));
    mostrar("a|b|c .split(\"|\")                  ", "a|b|c".split("|"));
    mostrar("a|b|c .split(\"\\\\|\")                ", "a|b|c".split("\\|"));
    mostrar("1.5.2 .split(\".\")                  ", "1.5.2".split("."));
    mostrar("1.5.2 .split(\"\\\\.\")                ", "1.5.2".split("\\."));

    System.out.println("parseFloat(\" 1.5 \") = " + Float.parseFloat(" 1.5 "));
    try {
        Integer.parseInt(" 42");
    } catch (NumberFormatException e) {
        System.out.println("parseInt(\" 42\") falha: " + e.getMessage());
    }
    System.out.println("parseInt(\" 42\".trim()) = " + Integer.parseInt(" 42".trim()));
}

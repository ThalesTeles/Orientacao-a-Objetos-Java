import java.util.Locale;

// Guia 18, etapa 3: o texto de um número depende do Locale; o arquivo não pode depender da máquina.
void main() {
    float saldo = 1500.5f;
    Locale brasil = Locale.of("pt", "BR");
    System.out.println("String.valueOf:       " + String.valueOf(saldo));
    System.out.println("format com Locale.ROOT: " + String.format(Locale.ROOT, "%.2f", saldo));
    System.out.println("format com pt-BR:     " + String.format(brasil, "%.2f", saldo));
    try {
        Float.parseFloat(String.format(brasil, "%.2f", saldo));
    } catch (NumberFormatException e) {
        System.out.println("parseFloat do texto pt-BR falha: " + e.getMessage());
    }

    float preciso = 3.14159f;
    float depoisDoArquivo = Float.parseFloat(String.valueOf(preciso));
    System.out.println("ida e volta com valueOf: " + preciso + " -> " + depoisDoArquivo + " igual? " + (preciso == depoisDoArquivo));
    float cortado = Float.parseFloat(String.format(Locale.ROOT, "%.2f", preciso));
    System.out.println("ida e volta com %.2f:    " + preciso + " -> " + cortado + " igual? " + (preciso == cortado));
}

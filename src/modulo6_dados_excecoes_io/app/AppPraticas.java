import java.util.ArrayList;
import java.util.List;

// Guia 17, etapa 7: maus hábitos e as suas correções.
// 1) catch vazio: a falha desaparece.
int lerSilencioso(String texto) {
    try {
        return Integer.parseInt(texto);
    } catch (NumberFormatException e) {
        // engolida
    }
    return 0;
}

// 2) Exceção como fluxo normal: parseInt só para descobrir se é número.
boolean ehNumeroRuim(String texto) {
    try {
        Integer.parseInt(texto);
        return true;
    } catch (NumberFormatException e) {
        return false;
    }
}

// 2') Quando a falha é ESPERADA, valide com uma condição.
boolean ehNumero(String texto) {
    if (texto == null || texto.isEmpty()) {
        return false;
    }
    int inicio = texto.charAt(0) == '-' ? 1 : 0;
    if (inicio == texto.length()) {
        return false;
    }
    for (int i = inicio; i < texto.length(); i++) {
        if (!Character.isDigit(texto.charAt(i))) {
            return false;
        }
    }
    return true;
}

// 3) Perder a causa ao traduzir a exceção.
void traducaoSemCausa(String texto) {
    try {
        Integer.parseInt(texto);
    } catch (NumberFormatException e) {
        throw new IllegalStateException("configuração inválida");
    }
}

// 3') Preservar a causa.
void traducaoComCausa(String texto) {
    try {
        Integer.parseInt(texto);
    } catch (NumberFormatException e) {
        throw new IllegalStateException("configuração inválida: " + texto, e);
    }
}

// 4) catch (Exception) que mascara um erro de programação.
void somarMascarado(List<Integer> numeros) {
    try {
        int soma = 0;
        for (int i = 0; i <= numeros.size(); i++) {   // erro de programação: deveria ser <
            soma += numeros.get(i);
        }
        System.out.println("soma = " + soma);
    } catch (Exception e) {
        System.out.println("algo deu errado");
    }
}

void main() {
    System.out.println("1) catch vazio: lerSilencioso(\"12x\") = " + lerSilencioso("12x"));
    System.out.println("2) ehNumeroRuim(\"12x\") = " + ehNumeroRuim("12x") + "; ehNumero(\"12x\") = " + ehNumero("12x"));
    // A validação manual repete a regra do parseInt e pode divergir dela:
    System.out.println("2') ehNumero(\"99999999999\") = " + ehNumero("99999999999"));
    try {
        Integer.parseInt("99999999999");
    } catch (NumberFormatException e) {
        System.out.println("    mas parseInt recusa: " + e.getMessage());
    }
    try {
        traducaoSemCausa("abc");
    } catch (IllegalStateException e) {
        System.out.println("3) sem causa: " + e.getMessage() + " | causa = " + e.getCause());
    }
    try {
        traducaoComCausa("abc");
    } catch (IllegalStateException e) {
        System.out.println("3') com causa: " + e.getMessage() + " | causa = " + e.getCause());
    }
    System.out.print("4) ");
    somarMascarado(new ArrayList<>(List.of(1, 2, 3)));
}

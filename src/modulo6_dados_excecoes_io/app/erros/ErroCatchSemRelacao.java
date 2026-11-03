// ERRO INTENCIONAL (Guia 17): multi-catch com tipos em relação de herança.
// Não compila: Alternatives in a multi-catch statement cannot be related by subclassing.
void main() {
    try {
        System.out.println(Integer.parseInt("x"));
    } catch (NumberFormatException | IllegalArgumentException e) {
        System.out.println(e.getMessage());
    }
}

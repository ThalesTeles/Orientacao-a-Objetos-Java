// ERRO INTENCIONAL (Guia 17): catch genérico antes do específico.
// Não compila: exception NumberFormatException has already been caught.
void main() {
    try {
        Integer.parseInt("x");
    } catch (RuntimeException e) {
        System.out.println("genérica");
    } catch (NumberFormatException e) {
        System.out.println("específica");
    }
}

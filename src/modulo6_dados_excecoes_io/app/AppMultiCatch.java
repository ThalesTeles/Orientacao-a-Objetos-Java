// Guia 17, etapa 3: vários catch, a ordem do mais específico para o mais genérico, e o multi-catch.
void tentar(String texto, int indice) {
    try {
        String[] partes = texto.split(",");
        int valor = Integer.parseInt(partes[indice].trim());
        System.out.println("100 / " + valor + " = " + (100 / valor));
    } catch (NumberFormatException e) {                          // subclasse de IllegalArgumentException
        System.out.println("não é inteiro: " + e.getMessage());
    } catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {   // multi-catch: tipos sem parentesco
        System.out.println("problema (" + e.getClass().getSimpleName() + "): " + e.getMessage());
    } catch (RuntimeException e) {                               // o mais genérico por último
        System.out.println("outro erro de execução: " + e);
    }
}

void main() {
    tentar("4,x,0", 0);
    tentar("4,x,0", 1);
    tentar("4,x,0", 2);
    tentar("4,x,0", 5);
    tentar(null, 0);
}

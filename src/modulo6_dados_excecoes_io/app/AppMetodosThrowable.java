import modulo6_dados_excecoes_io.excecoes.pilha.Cadeia;

// Guia 17, etapa 2: o que um Throwable sabe dizer sobre si mesmo.
void main() {
    try {
        Cadeia.relatorio(10, 0);
    } catch (ArithmeticException e) {
        System.out.println("getMessage():  " + e.getMessage());
        System.out.println("toString():    " + e);
        System.out.println("getCause():    " + e.getCause());
        StackTraceElement[] pilha = e.getStackTrace();
        System.out.println("quadros na pilha: " + pilha.length);
        for (StackTraceElement quadro : pilha) {
            System.out.println("  " + quadro.getClassName() + "." + quadro.getMethodName()
                + " (linha " + quadro.getLineNumber() + ")");
        }
        System.out.println("printStackTrace:");
        e.printStackTrace(System.out);
    }
}

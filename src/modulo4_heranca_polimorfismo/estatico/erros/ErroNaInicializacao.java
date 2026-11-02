// ERRO INTENCIONAL (Guia 11, Etapa 6): falha na inicialização da classe (compila, falha em execução).
class Calibracao {

    static final int FATOR = Integer.parseInt("dez");

    static int usar() {
        return FATOR * 2;
    }
}

public class ErroNaInicializacao {

    public static void main(String[] args) {
        try {
            Calibracao.usar();
        } catch (Throwable t) {
            System.out.println("1a vez: " + t.getClass().getSimpleName() + " | causa: " + t.getCause());
        }
        try {
            Calibracao.usar();
        } catch (Throwable t) {
            System.out.println("2a vez: " + t.getClass().getSimpleName() + " | " + t.getMessage());
        }
    }
}

package modulo4_heranca_polimorfismo.estatico.constantes;

/**
 * Duas declarações parecidas, com comportamentos de compilação diferentes (Guia 11, Etapa 4):
 * CONSTANTE é uma variável constante (inicializador é expressão constante) e é copiada
 * para as classes clientes; DO_MOMENTO é calculada na inicialização da classe e lida em execução.
 */
public class Versao {

    public static final int CONSTANTE = 1;
    public static final int DO_MOMENTO = Integer.parseInt("1");
}

// ERRO INTENCIONAL (Guia 11, Etapa 5): parâmetro final não pode ser reatribuído dentro do método.
public class ErroParametroFinal {

    static int dobrar(final int valor) {
        valor = valor * 2;
        return valor;
    }
}

// ERRO INTENCIONAL (Guia 11, Etapa 6): um bloco static precisa poder terminar normalmente.
public class ErroBlocoNaoCompleta {

    static {
        throw new RuntimeException("falhou ao carregar");
    }
}

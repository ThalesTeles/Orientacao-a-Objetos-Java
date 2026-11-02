// ERRO INTENCIONAL (Guia 11, Etapa 6): um inicializador não pode ler, pelo nome simples, um campo declarado depois dele.
public class ErroReferenciaAdiante {

    static int a = b + 1;
    static int b = 2;
}

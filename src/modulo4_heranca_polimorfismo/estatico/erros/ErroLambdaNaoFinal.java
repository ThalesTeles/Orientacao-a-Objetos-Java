// ERRO INTENCIONAL (Guia 11, Etapa 5): variável local usada em lambda precisa ser final ou efetivamente final.
public class ErroLambdaNaoFinal {

    public static void main(String[] args) {
        int contagem = 0;
        contagem++;
        Runnable r = () -> System.out.println(contagem);
        r.run();
    }
}

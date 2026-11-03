package modulo6_dados_excecoes_io.excecoes.exercicios;

/** Fixação 4 (Guia 17): quatro maus hábitos de tratamento de exceções, para o aluno achar e corrigir. */
public class LeitorRuim {

    public int lerQuantidade(String texto) {
        try {
            return Integer.parseInt(texto);
        } catch (Exception e) {
        }
        return -1;
    }

    public int media(int[] valores) {
        try {
            int soma = 0;
            for (int v : valores) {
                soma += v;
            }
            return soma / valores.length;
        } catch (Throwable t) {
            System.out.println("erro");
            return 0;
        }
    }

    public void converter(String texto) {
        try {
            Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new RuntimeException("falhou");
        }
    }
}

import java.util.Arrays;
import modulo6_dados_excecoes_io.colecoes.estoque.Produto;

// Guia 15, etapa 1: o tamanho do array é fixo; "crescer" e "remover" dão trabalho.
void main() {
    Produto[] estoque = new Produto[3];
    estoque[0] = new Produto(1, "Notebook", 3500.00);
    estoque[1] = new Produto(2, "Mouse sem fio", 120.00);
    estoque[2] = new Produto(3, "Teclado Mecânico", 250.00);
    System.out.println("length = " + estoque.length);

    // "Crescer": o array não cresce; criamos OUTRO maior e copiamos as referências.
    Produto[] maior = Arrays.copyOf(estoque, estoque.length + 1);
    maior[3] = new Produto(4, "Monitor", 900.00);
    System.out.println("length = " + maior.length + ", mesmo array? " + (maior == estoque));
    System.out.println(Arrays.toString(maior));

    // "Remover" o produto da posição 1: deslocar os seguintes para a esquerda e anular o último.
    int posicao = 1;
    for (int i = posicao; i < maior.length - 1; i++) {
        maior[i] = maior[i + 1];
    }
    maior[maior.length - 1] = null;
    System.out.println(Arrays.toString(maior));
}

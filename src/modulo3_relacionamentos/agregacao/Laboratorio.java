package modulo3_relacionamentos.agregacao;

// Agregação: o laboratório guarda referências a microscópios que foram criados fora dele
// e que continuam existindo se o laboratório deixar de existir.
public class Laboratorio {

    private final String nome;
    private final Microscopio[] bancada;
    private int quantidade;

    public Laboratorio(String nome, int capacidade) {
        this.nome = nome;
        this.bancada = new Microscopio[capacidade];
        this.quantidade = 0;
    }

    // A parte chega pronta, pelo parâmetro: o laboratório não a cria.
    public boolean instalar(Microscopio microscopio) {
        if (this.quantidade == this.bancada.length) {
            return false;
        }
        this.bancada[this.quantidade] = microscopio;
        this.quantidade++;
        return true;
    }

    // Retirar entrega a parte a quem pediu: ela continua existindo fora do laboratório.
    public Microscopio retirar(String serie) {
        for (int i = 0; i < this.quantidade; i++) {
            if (this.bancada[i].getSerie().equals(serie)) {
                Microscopio retirado = this.bancada[i];
                for (int j = i; j < this.quantidade - 1; j++) {
                    this.bancada[j] = this.bancada[j + 1];
                }
                this.quantidade--;
                this.bancada[this.quantidade] = null;
                return retirado;
            }
        }
        return null;
    }

    // Transferência sem perder a parte: confere o destino antes de retirar da origem.
    public boolean transferir(String serie, Laboratorio destino) {
        if (destino.quantidade == destino.bancada.length) {
            return false;
        }
        Microscopio microscopio = this.retirar(serie);
        if (microscopio == null) {
            return false;
        }
        return destino.instalar(microscopio);
    }

    public void listar() {
        System.out.println("Laboratório " + this.nome + ":");
        for (int i = 0; i < this.quantidade; i++) {
            System.out.println("  " + this.bancada[i].descrever());
        }
    }

    public int getQuantidade() {
        return this.quantidade;
    }
}

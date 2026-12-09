package aula_25;

public class ContaCorrente implements Tributavel{

    // ATRIBUTOS de instância
    private String titular;
    private double valor;

    // CONSTRUTORES
    public ContaCorrente(double valor){
        this.valor = valor;
    }

    // MÉTODOS de instancia
    @Override
    public double calcularTributos() {
        return getValor() * ALIQUOTA_PADRAO;
    }

    // Getters e Setters
    public String getTitular() {
        return titular;
    }

    public double getValor() {
        return valor;
    }
    public static void main(String[] args) {
        //ContaCorrente c1 = new ContaCorrente();
    }
}

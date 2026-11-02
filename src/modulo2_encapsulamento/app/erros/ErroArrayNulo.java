// ERRO INTENCIONAL (Guia 5, fixação 7): compila, mas o atributo leituras nunca recebe um array.
class EstufaIncompleta {

    private double[] leituras;
    private int quantidadeLeituras;

    EstufaIncompleta(String nome) {
    }

    void registrar(double temperaturaC) {
        leituras[quantidadeLeituras] = temperaturaC;
        quantidadeLeituras++;
    }
}

void main() {
    EstufaIncompleta e = new EstufaIncompleta("A");
    e.registrar(24.0);
}

// ERRO INTENCIONAL (Guia 11, Etapa 3): método static não tem this nem enxerga membros de instância.
public class ErroStaticAcessaInstancia {

    private float saldo = 100.0f;

    public void depositar(float valor) {
        saldo += valor;
    }

    public static float dobro() {
        return this.saldo * 2;
    }

    public static float triplo() {
        return saldo * 3;
    }

    public static void rotina() {
        depositar(10.0f);
    }
}

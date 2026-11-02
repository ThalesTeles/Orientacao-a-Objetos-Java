// ERRO INTENCIONAL (Guia 5): o tipo de retorno não faz parte da assinatura.
public class ErroSobrecargaPeloRetorno {

    public int medir(double cm) {
        return (int) cm;
    }

    public double medir(double cm) {
        return cm;
    }
}

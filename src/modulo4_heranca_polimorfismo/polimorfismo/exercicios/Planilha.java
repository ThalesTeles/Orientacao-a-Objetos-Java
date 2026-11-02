package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

public class Planilha {

    public static float total(Coleta[] coletas) {
        float soma = 0.0f;
        for (Coleta coleta : coletas) {
            soma += coleta.custoDaColeta();
        }
        return soma;
    }
}

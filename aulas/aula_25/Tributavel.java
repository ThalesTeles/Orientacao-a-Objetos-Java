package aula_25;

public interface Tributavel {
    double ALIQUOTA_PADRAO = 0.01;
    double calcularTributos();
    default String resumoTributos(){
        //System.out.printf("%d %f %s", 1, 0.2, "qualquer");
        return String.format("Tributos %.2f", calcularTributos());
    }
}

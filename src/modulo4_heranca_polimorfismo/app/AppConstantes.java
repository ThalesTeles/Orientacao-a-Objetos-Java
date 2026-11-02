import modulo4_heranca_polimorfismo.estatico.constantes.Faixas;
import modulo4_heranca_polimorfismo.estatico.constantes.Fisica;
import java.util.Arrays;

// Guia 11, Etapa 4: static final e o que final não impede.
void main() {
    System.out.println("--- constantes");
    System.out.println("Avogadro = " + Fisica.AVOGADRO + " mol^-1");
    System.out.println("R = " + Fisica.CONSTANTE_DOS_GASES + " J/(mol.K)");
    System.out.println("minutos por dia = " + Fisica.MINUTOS_POR_DIA);
    double pressao = Fisica.pressao(1.0, 273.15, 0.0224);
    System.out.printf("1 mol a 273,15 K em 22,4 L: %.0f Pa%n", pressao);
    System.out.printf("moléculas em 0,5 mol: %.3e%n", Fisica.moleculas(0.5));

    System.out.println("--- final fixa a referência, não o conteúdo");
    System.out.println("antes:  " + Arrays.toString(Faixas.LIMITES_EM_MG));
    Faixas.LIMITES_EM_MG[0] = 999;
    System.out.println("depois: " + Arrays.toString(Faixas.LIMITES_EM_MG));
    System.out.println("lista protegida: " + Faixas.LIMITES_PROTEGIDOS);
    try {
        Faixas.LIMITES_PROTEGIDOS.set(0, 999);
    } catch (UnsupportedOperationException e) {
        System.out.println("List.of recusa a alteração: " + e.getClass().getSimpleName());
    }
}

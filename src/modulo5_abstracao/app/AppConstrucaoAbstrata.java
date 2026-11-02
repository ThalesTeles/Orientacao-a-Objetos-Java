import modulo5_abstracao.abstrata.medicao.Pluviometro;
import modulo5_abstracao.abstrata.medicao.PluviometroSeguro;
import modulo5_abstracao.abstrata.medicao.SensorDePh;

// Guia 12, etapa 4: construtores em classes abstratas.
void main() {
    System.out.println("--- ordem numa cadeia abstrata ---");
    new SensorDePh();

    System.out.println("--- método abstrato chamado no construtor ---");
    new Pluviometro("P-01", 250.0f);

    System.out.println("--- versão corrigida ---");
    PluviometroSeguro seguro = new PluviometroSeguro("P-02", 250.0f);
    System.out.println(seguro.descrever());
}

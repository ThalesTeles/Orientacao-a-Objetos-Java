import modulo3_relacionamentos.agregacao.Laboratorio;
import modulo3_relacionamentos.agregacao.Microscopio;
import modulo3_relacionamentos.composicao.ExperimentoCopiavel;

// Guia 8, extras: cópia profunda × rasa de um todo e transferência de uma parte entre dois todos.
void main() {
    ExperimentoCopiavel original = new ExperimentoCopiavel("Germinação", 3);
    original.registrar(12.5);
    original.registrar(14.0);

    ExperimentoCopiavel profunda = original.copiaProfunda();
    ExperimentoCopiavel rasa = original.copiaRasa();
    original.corrigir(0, 99.0);
    System.out.println("original: " + original.valorDe(0));
    System.out.println("cópia profunda: " + profunda.valorDe(0));
    System.out.println("cópia rasa: " + rasa.valorDe(0));

    Laboratorio botanica = new Laboratorio("Botânica", 2);
    Laboratorio ecologia = new Laboratorio("Ecologia", 1);
    botanica.instalar(new Microscopio("MIC-01"));
    botanica.instalar(new Microscopio("MIC-02"));
    System.out.println("MIC-01 para a Ecologia: " + botanica.transferir("MIC-01", ecologia));
    System.out.println("MIC-02 para a Ecologia (cheia): " + botanica.transferir("MIC-02", ecologia));
    botanica.listar();
    ecologia.listar();
}

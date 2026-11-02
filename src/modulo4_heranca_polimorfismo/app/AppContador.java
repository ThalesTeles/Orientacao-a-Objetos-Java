import modulo4_heranca_polimorfismo.estatico.contador.ContaComContadorErrado;
import modulo4_heranca_polimorfismo.estatico.contador.ContaNumerada;

// Guia 11, Etapas 1 e 2: contador de instância (errado) contra contador de classe.
void main() {
    System.out.println("--- contador de instância");
    ContaComContadorErrado a = new ContaComContadorErrado("Thales Teles");
    ContaComContadorErrado b = new ContaComContadorErrado("Márcia Ramos");
    System.out.println(a.getTitular() + ": " + a.getQuantidade());
    System.out.println(b.getTitular() + ": " + b.getQuantidade());

    System.out.println("--- contador de classe");
    System.out.println("antes de qualquer conta: total = " + ContaNumerada.getTotalDeContas()
            + ", próximo = " + ContaNumerada.getProximoNumero());
    ContaNumerada thales = new ContaNumerada("Thales Teles", 500.0f);
    ContaNumerada marcia = new ContaNumerada("Márcia Ramos", 800.0f);
    ContaNumerada ana = new ContaNumerada("Ana Souza", 120.0f);
    System.out.println(thales);
    System.out.println(marcia);
    System.out.println(ana);
    System.out.println("total = " + ContaNumerada.getTotalDeContas()
            + ", próximo = " + ContaNumerada.getProximoNumero());
}

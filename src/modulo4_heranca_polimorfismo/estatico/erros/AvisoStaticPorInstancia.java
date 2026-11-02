import modulo4_heranca_polimorfismo.estatico.contador.ContaNumerada;

// AVISO INTENCIONAL (Guia 11, Etapa 2): compila, mas -Xlint:static avisa que o método static foi chamado por uma instância.
public class AvisoStaticPorInstancia {

    public static void main(String[] args) {
        ContaNumerada conta = new ContaNumerada("Thales Teles", 500.0f);
        System.out.println(conta.getTotalDeContas());
    }
}

package modulo3_relacionamentos.herbario;

// Mesmo pacote de Exsicata: pode chamar o método de acesso de pacote.
public class Curadoria {

    private final String curador;

    public Curadoria(String curador) {
        this.curador = curador;
    }

    public void revisar(Exsicata exsicata) {
        exsicata.registrarRevisao();
        System.out.println(curador + " revisou " + exsicata.getCodigo());
    }
}

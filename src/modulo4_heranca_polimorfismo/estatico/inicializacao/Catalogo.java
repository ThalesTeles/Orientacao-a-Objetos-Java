package modulo4_heranca_polimorfismo.estatico.inicializacao;

/**
 * Inicialização sob demanda (Extra 2 do Guia 11): a instância única só é criada
 * quando Catalogo.obter() é chamado pela primeira vez, e a JVM garante a segurança entre threads.
 */
public final class Catalogo {

    private Catalogo() {
        System.out.println("Catalogo: construído");
    }

    private static final class Guardiao {
        static final Catalogo UNICO = new Catalogo();
    }

    public static Catalogo obter() {
        return Guardiao.UNICO;
    }

    public String nome() {
        return "Catálogo de espécies";
    }
}

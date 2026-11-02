package modulo3_relacionamentos.aninhadas;

// Exemplo de static nested com membro static e de acesso a campo static do externo.
public class Cultivo {

    private static int cultivos = 0;
    private final String especie;

    public Cultivo(String especie) {
        this.especie = especie;
        cultivos++;
    }

    public static class Contagem {
        public int total() {
            return cultivos;                // campo static do externo: permitido
        }
    }

    public String getEspecie() {
        return this.especie;
    }
}

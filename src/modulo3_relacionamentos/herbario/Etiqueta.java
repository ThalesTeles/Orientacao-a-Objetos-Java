package modulo3_relacionamentos.herbario;

// Sem "public": a classe só existe para o pacote herbario (acesso de pacote).
class Etiqueta {

    private final String codigo;
    private final String especie;

    Etiqueta(String codigo, String especie) {
        this.codigo = codigo;
        this.especie = especie;
    }

    String texto() {
        return "[" + codigo + "] " + especie;
    }
}

import modulo5_abstracao.conta.Tributavel;

// ERRO INTENCIONAL (Guia 13): o método da interface é public; implementar sem public reduz a visibilidade.
class Teimosa implements Tributavel {
    float calcularTributos() {
        return 0;
    }
}

void main() {
}

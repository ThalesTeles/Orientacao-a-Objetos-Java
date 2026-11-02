import modulo4_heranca_polimorfismo.heranca.conta.ContaEspecial;

// ERRO INTENCIONAL (Guia 9): construtores não são herdados; ContaEspecial só tem o de quatro parâmetros.
void main() {
    ContaEspecial conta = new ContaEspecial("Márcia Ramos", 2002, 500.0f);
}

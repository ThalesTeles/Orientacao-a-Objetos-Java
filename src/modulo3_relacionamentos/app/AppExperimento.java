import modulo3_relacionamentos.composicao.Experimento;

// Guia 8, etapa 3: composição. O todo cria as partes e só entrega valores.
void main() {
    Experimento germinacao = new Experimento("Germinação do ipê", 4);
    germinacao.registrar(12.5);
    germinacao.registrar(14.0);
    germinacao.registrar(13.5);

    System.out.println(germinacao.getNome() + ": " + germinacao.getTotal() + " medições");
    System.out.println("Segunda medição: " + germinacao.valorDe(1));
    System.out.println("Média: " + germinacao.media());
}

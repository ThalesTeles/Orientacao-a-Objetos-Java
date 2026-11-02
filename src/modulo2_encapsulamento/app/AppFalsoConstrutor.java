import modulo2_encapsulamento.construtores.Muda;

// Guia 5, resolvido 3: Muda() com tipo de retorno é um método comum, e não um construtor.
void main() {
    Muda m = new Muda();
    System.out.println(m.getNome());
    m.Muda();
    System.out.println(m.getNome());
}

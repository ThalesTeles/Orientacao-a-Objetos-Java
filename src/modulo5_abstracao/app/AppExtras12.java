import modulo5_abstracao.animal.Animal;

// Guia 12, extras: subclasse anônima de uma classe abstrata (o construtor de Animal roda normalmente).
void main() {
    Animal boto = new Animal("Boto-cor-de-rosa") {
        @Override
        public void emitirSom() {
            System.out.println("Assobio");
        }
    };
    System.out.println(boto);
    boto.emitirSom();
    System.out.println(boto.getClass().getName() + " | superclasse: " + boto.getClass().getSuperclass().getSimpleName());
}

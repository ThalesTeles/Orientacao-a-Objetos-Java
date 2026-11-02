// ERRO INTENCIONAL (Guia 9): a hierarquia não pode formar um ciclo.
class A extends B {
}

class B extends A {
}

void main() {
}

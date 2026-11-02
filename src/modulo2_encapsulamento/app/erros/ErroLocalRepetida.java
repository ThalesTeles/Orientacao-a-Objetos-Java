// ERRO INTENCIONAL (Guia 6): uma variável local não pode repetir o nome de um parâmetro nem o de outra local ao alcance.
void f(double alturaCm) {
    double alturaCm = 3;
}

void g() {
    int i = 0;
    {
        int i = 1;
    }
}

void main() {
}

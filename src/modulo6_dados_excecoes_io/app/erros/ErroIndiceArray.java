// ERRO INTENCIONAL (Guia 17): índice fora dos limites do array.
void main() {
    int[] medidas = {7, 9, 12};
    System.out.println(medidas[2]);
    System.out.println(medidas[3]);                       // ArrayIndexOutOfBoundsException
}

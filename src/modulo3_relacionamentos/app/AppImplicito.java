// Guia 7, etapa 2: no arquivo compacto, o módulo java.base é importado sozinho (JLS 7.3).
// Nenhuma linha import, e Scanner, Arrays e LocalDate funcionam.
void main() {
    Scanner teclado = new Scanner("Ipê 100");
    System.out.println(teclado.next() + " " + teclado.nextInt());

    int[] medidas = {30, 10, 20};
    Arrays.sort(medidas);
    System.out.println(Arrays.toString(medidas));

    System.out.println(LocalDate.of(2026, 11, 2).getDayOfWeek());
}

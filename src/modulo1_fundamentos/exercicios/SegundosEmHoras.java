// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
void main() {
    int seg = 3725;
    int horas = seg / 3600;
    int minutos = seg % 3600 / 60;
    int segundos = seg % 60;
    System.out.println(horas + "h " + minutos + "min " + segundos + "s");
}

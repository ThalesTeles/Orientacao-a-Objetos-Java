import static java.lang.Math.PI;
import static java.lang.Math.sqrt;

// Guia 7, extras: import static traz membros static pelo nome simples (static: Guia 11).
void main() {
    double raio = 2;
    System.out.println("área: " + PI * raio * raio);
    System.out.println("diagonal do quadrado de lado 3: " + sqrt(3 * 3 + 3 * 3));
}

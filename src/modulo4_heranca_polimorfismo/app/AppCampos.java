import java.lang.reflect.Field;
import modulo4_heranca_polimorfismo.heranca.conta.ContaEspecial;

void main() {
    // Quais campos cada nível da hierarquia declara?
    Class<?> nivel = ContaEspecial.class;
    while (nivel != null) {
        System.out.print(nivel.getSimpleName() + " declara:");
        for (Field campo : nivel.getDeclaredFields()) {
            System.out.print(" " + campo.getName());
        }
        System.out.println();
        nivel = nivel.getSuperclass();
    }
}

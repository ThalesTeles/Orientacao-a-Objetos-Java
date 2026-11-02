import java.lang.reflect.Field;
import java.util.ArrayList;

// Guia 15, etapa 1: espia o array interno do ArrayList (campo privado elementData) e mostra a capacidade.
// Reflexão sobre classe do JDK exige abrir o pacote:
//   java --add-opens java.base/java.util=ALL-UNNAMED -cp <saida> modulo6_dados_excecoes_io/app/AppCapacidade.java
int capacidade(ArrayList<?> lista) throws ReflectiveOperationException {
    Field campo = ArrayList.class.getDeclaredField("elementData");
    campo.setAccessible(true);
    return ((Object[]) campo.get(lista)).length;
}

void main() throws ReflectiveOperationException {
    ArrayList<Integer> lista = new ArrayList<>();
    System.out.println("vazia: capacidade " + capacidade(lista));
    int anterior = capacidade(lista);
    for (int i = 0; i < 40; i++) {
        lista.add(i);
        if (capacidade(lista) != anterior) {
            anterior = capacidade(lista);
            System.out.println("size " + lista.size() + ": capacidade " + anterior);
        }
    }
}

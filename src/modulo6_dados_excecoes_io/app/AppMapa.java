import java.util.HashMap;
import java.util.Map;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;

// Guia 16, etapa 2: as operações básicas de um HashMap<Integer, ContaBancaria>.
void main() {
    Map<Integer, ContaBancaria> contas = new HashMap<>();
    ContaBancaria thales = new ContaCorrente("Thales Teles", 2000.0f);
    ContaBancaria marcia = new ContaEspecial("Márcia Ramos", 150.0f, 1000.0f);
    ContaBancaria ana = new ContaCorrente("Ana Lima", 700.0f);

    contas.put(thales.getNumero(), thales);
    contas.put(marcia.getNumero(), marcia);
    contas.put(ana.getNumero(), ana);
    System.out.println("size = " + contas.size());
    System.out.println(contas);

    System.out.println("get(1001) = " + contas.get(1001));
    System.out.println("get(9999) = " + contas.get(9999));
    System.out.println("containsKey(1002) = " + contas.containsKey(1002));
    System.out.println("containsValue(ana) = " + contas.containsValue(ana));

    ContaBancaria anterior = contas.put(1002, thales);
    System.out.println("put(1002, ...) devolveu " + anterior);
    System.out.println("size = " + contas.size() + ", get(1002) = " + contas.get(1002));

    ContaBancaria novo = contas.putIfAbsent(1002, ana);
    System.out.println("putIfAbsent(1002, ...) devolveu " + novo + ", get(1002) = " + contas.get(1002));
    contas.putIfAbsent(1003, ana);
    System.out.println("putIfAbsent(1003, ...) inseriu: size = " + contas.size());

    System.out.println("getOrDefault(7, thales) = " + contas.getOrDefault(7, thales));
    ContaBancaria removida = contas.remove(1003);
    System.out.println("remove(1003) devolveu " + removida + ", size = " + contas.size());
    System.out.println("remove(1003) de novo devolveu " + contas.remove(1003));
}

import modulo2_encapsulamento.construtores.Estufa;
import modulo2_encapsulamento.construtores.Lote;

// Guia 5, etapa 5: valores padrão, inicializadores, blocos e a ordem em que tudo acontece.
void main() {
    Estufa a = new Estufa("Estufa A");
    Estufa b = new Estufa("Estufa B", 18.5);
    a.registrar(24.0);
    b.registrar(18.0);
    b.registrar(19.0);
    System.out.println(a.descrever());
    System.out.println(b.descrever());

    System.out.println("new Lote():");
    Lote lote = new Lote();
    System.out.println(lote.descrever());
}

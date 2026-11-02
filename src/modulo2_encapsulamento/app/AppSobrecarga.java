import modulo2_encapsulamento.construtores.Planta;

// Guia 5, etapa 4: sobrecarga de métodos e escolha, pelo compilador, da versão a executar.
String quanto(int x) {
    return "int";
}

String quanto(long x) {
    return "long";
}

String quanto(double x) {
    return "double";
}

String quanto(Integer x) {
    return "Integer";
}

String quanto(Object x) {
    return "Object";
}

void main() {
    Planta ipe = new Planta("Ipê", 100);
    ipe.regar();
    System.out.println(ipe.descrever());
    ipe.regar(0.5);
    System.out.println(ipe.descrever());

    byte b = 7;
    char c = 'a';
    float f = 2.5f;
    System.out.println("quanto(5)       -> " + quanto(5));
    System.out.println("quanto(5L)      -> " + quanto(5L));
    System.out.println("quanto(b)       -> " + quanto(b));
    System.out.println("quanto(c)       -> " + quanto(c));
    System.out.println("quanto(f)       -> " + quanto(f));
    System.out.println("quanto(2.5)     -> " + quanto(2.5));
    System.out.println("quanto(Integer) -> " + quanto(Integer.valueOf(5)));
    System.out.println("quanto(\"ipê\")   -> " + quanto("ipê"));
}

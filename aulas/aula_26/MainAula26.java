import aula_26.Operadores;

void main(){
    System.out.println(Operadores.soma(1));
    System.out.println(Operadores.soma(1.5));
    System.out.println(Operadores.soma(10, 20));
    System.out.println(Operadores.soma(10, 20, 30));

    Operadores op = new Operadores();
    Operadores.soma(1);
}

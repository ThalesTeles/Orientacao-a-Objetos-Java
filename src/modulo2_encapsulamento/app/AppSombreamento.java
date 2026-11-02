import modulo2_encapsulamento.encapsulamento.Planta;
import modulo2_encapsulamento.encapsulamento.Sombreamento;

// Guia 6, etapa 4: atributo, parâmetro e variável local com o mesmo nome; this como argumento implícito.
void main() {
    Sombreamento s = new Sombreamento();
    System.out.println(s.doParametro(10));
    System.out.println(s.daLocal());
    System.out.println(s.doBloco());

    s.atribuirComThis(70);
    System.out.println(s.doParametro(1));
    System.out.println("getAlturaCm() = " + s.getAlturaCm());

    // this dentro de maiorQue: a planta que recebe a chamada; outra: o argumento
    Planta ipe = new Planta("Ipê", 120);
    Planta samambaia = new Planta("Samambaia", 40);
    System.out.println("ipe.maiorQue(samambaia) = " + ipe.maiorQue(samambaia));
    System.out.println("samambaia.maiorQue(ipe) = " + samambaia.maiorQue(ipe));

    // return this: as chamadas se encadeiam sobre o mesmo objeto
    ipe.crescer(10).crescer(5).regar();
    System.out.println(ipe.descrever());
}

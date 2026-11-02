import modulo2_encapsulamento.construtores.Planta;

// Guia 5, etapas 2 e 3: construtor com parâmetros, sobrecarga de construtores e encadeamento com this(...).
void main() {
    Planta ipe = new Planta("Ipê", 100, 2.5);
    Planta samambaia = new Planta("Samambaia", 40);
    Planta boldo = new Planta("Boldo");
    Planta anonima = new Planta();
    Planta invalida = new Planta("Muda", -30);

    System.out.println(ipe.descrever());
    System.out.println(samambaia.descrever());
    System.out.println(boldo.descrever());
    System.out.println(anonima.descrever());
    System.out.println(invalida.descrever());
}

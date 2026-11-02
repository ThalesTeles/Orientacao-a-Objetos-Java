import modulo2_encapsulamento.construtores.Planta;

// ERRO INTENCIONAL (Guia 5, fixação 3): somente as linhas 1, 2 e 6 compilam.
void main() {
    Planta a = new Planta();                 // linha 1
    Planta b = new Planta("Ipê");            // linha 2
    Planta c = new Planta(30);               // linha 3
    Planta d = new Planta("Ipê", "alta");    // linha 4
    Planta e = new Planta(50, "Ipê");        // linha 5
    Planta f = new Planta("Ipê", 30, 1);     // linha 6
    Planta g = new Planta("Ipê", 30, "sim"); // linha 7
}

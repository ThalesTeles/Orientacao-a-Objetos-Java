package modulo2_encapsulamento.encapsulamento;

// Classe imutável: atributos final, nenhum método set, "alterar" devolve outro objeto.
public class Coordenada {

    private final double latitude;
    private final double longitude;

    public Coordenada(double latitude, double longitude) {
        if (latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("latitude fora de [-90, 90]: " + latitude);
        }
        if (longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("longitude fora de [-180, 180]: " + longitude);
        }
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    // não altera este objeto: devolve uma coordenada nova
    public Coordenada deslocar(double dLatitude, double dLongitude) {
        return new Coordenada(latitude + dLatitude, longitude + dLongitude);
    }

    public String descrever() {
        return "(" + latitude + ", " + longitude + ")";
    }
}

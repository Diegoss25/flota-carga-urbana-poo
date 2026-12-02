public class MotocicletaCarga extends Vehiculo {
    private static final double TARIFA_POR_KM = 800.0;
    private static final double CARGO_FIJO_AGILIDAD = 3000.0;

    private int cilindraje;

    public MotocicletaCarga(String placa, double capacidadCargaKg, double kilometraje, int cilindraje) {
        super(placa, capacidadCargaKg, kilometraje);
        this.cilindraje = Math.max(0, cilindraje);
    }

    public int getCilindraje() {
        return cilindraje;
    }

    @Override
    public double calcularCostoEnvio(double distanciaKm, double pesoCargoKg) {
        return (distanciaKm * TARIFA_POR_KM) + CARGO_FIJO_AGILIDAD;
    }

    @Override
    public String obtenerFichaTecnica() {
        return super.obtenerFichaTecnica() + " | Cilindraje: " + cilindraje + " cc (Tipo: Motocicleta)";
    }
}
public class CamionElectrico extends Vehiculo {
    private static final double TARIFA_POR_KM = 1200.0;
    private static final double RECARGO_POR_KG = 50.0;
    private static final double FACTOR_DESCUENTO_ECOLOGICO = 0.85; // 15% de descuento

    private double capacidadBateriaKWh;

    public CamionElectrico(String placa, double capacidadCargaKg, double kilometraje, double capacidadBateriaKWh) {
        super(placa, capacidadCargaKg, kilometraje);
        this.capacidadBateriaKWh = Math.max(0.0, capacidadBateriaKWh);
    }

    public double getCapacidadBateriaKWh() {
        return capacidadBateriaKWh;
    }

    @Override
    public double calcularCostoEnvio(double distanciaKm, double pesoCargoKg) {
        double tarifaBase = distanciaKm * TARIFA_POR_KM;
        double recargoPeso = pesoCargoKg * RECARGO_POR_KG;
        return (tarifaBase + recargoPeso) * FACTOR_DESCUENTO_ECOLOGICO;
    }

    @Override
    public String obtenerFichaTecnica() {
        return super.obtenerFichaTecnica() + " | Bateria: " + capacidadBateriaKWh + " kWh (Tipo: Electrico)";
    }
}
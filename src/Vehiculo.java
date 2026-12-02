public abstract class Vehiculo {
    private String placa;
    private double capacidadCargaKg;
    private double kilometraje;

    public Vehiculo(String placa, double capacidadCargaKg, double kilometraje) {
        setPlaca(placa);
        setCapacidadCargaKg(capacidadCargaKg);
        setKilometraje(kilometraje);
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa != null && !placa.trim().isEmpty()) {
            this.placa = placa.trim().toUpperCase();
        } else {
            this.placa = "SIN-PLACA";
        }
    }

    public double getCapacidadCargaKg() {
        return capacidadCargaKg;
    }

    public void setCapacidadCargaKg(double capacidadCargaKg) {
        this.capacidadCargaKg = Math.max(0.0, capacidadCargaKg);
    }

    public double getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(double kilometraje) {
        this.kilometraje = Math.max(0.0, kilometraje);
    }

    public abstract double calcularCostoEnvio(double distanciaKm, double pesoCargoKg);

    public String obtenerFichaTecnica() {
        return "Placa: " + placa + " | Carga Max: " + capacidadCargaKg + " kg | KM: " + kilometraje;
    }
}
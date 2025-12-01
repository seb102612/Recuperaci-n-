

public class EnvioLocal extends Envio {
    private int distanciaKm;

    
    public EnvioLocal(String cod, String dest, double costoB, int distancia) {
        super(cod, dest, costoB);
        distanciaKm = distancia;
    }


    @Override
    public String obtenerDetalles() {
        String detallesBase = super.obtenerDetalles()
        
        return detallesBase + " - Distancia: " + distanciaKm + " km";
    }

    
    @Override
    public double calcularCostoTotal() {
        return getCostBase();
    }
}



public class EnvioInternacional extends Envio {
    private double impuestoAduana;

    
    public EnvioInternacional(String cod, String dest, double costoB, double impuesto) {
        super(cod, dest, costoB);
        impuestoAduana = impuesto;
    }

    
    @Override
    public String obtenerDetalles() {
        String detallesBase = super.obtenerDetalles();
        
        return detallesBase + " - Impuesto Aduana: " + impuestoAduana;
    }

    
    @Override
    public double calcularCostoTotal() {
        return getCostoBase() + impuestoAduana;
    }
}

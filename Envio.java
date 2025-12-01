public class Envio {
    
    private String codigo;
    private String destinatario;
    private double costoBase;

    
    public Envio(String cod, String dest, double costoB) {
        codigo = cod;
        destinatario = dest;
        costoBase = costoB;
    }

    
    public String getCodigo() {
        return codigo;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public double getCostoBase() {
        return costoBase;
    }

    
    public void setDestinatario(String nuevoDestinatario) {
        destinatario = nuevoDestinatario;
    }

    public void setCostoBase(double nuevoCostoBase) {
        costoBase = nuevoCostoBase;
    }

    
    public String obtenerDetalles() {
        
        return "Código: " + codigo + " - Destinatario: " + destinatario + " - Costo Base: " + costoBase;
    }

    
    public double calcularCostoTotal() {
        return costoBase;
    }
}

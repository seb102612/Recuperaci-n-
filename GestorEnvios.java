public class GestorEnvios {
    
    private Envio[] envios;
    private int contadorEnvios;

    
    public GestorEnvios(int capacidad) {
        envios = new Envio[capacidad];
        contadorEnvios = 0;
    }

    
    public void agregarEnvio(Envio e) {
        if (contadorEnvios < envios.length) {
            envios[contadorEnvios] = e;
            contadorEnvios++;
        } else {
            System.out.println("El gestor está lleno. No se pudo agregar el envío.");
        }
    }

    public Envio[] getEnvios() {
        return envios;
    }

    public int getContadorEnvios() {
        return contadorEnvios;
    }
}
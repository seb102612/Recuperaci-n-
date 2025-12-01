public class Main {
    public static void main(String[] args) {
        
        GestorEnvios gestor = new GestorEnvios(4);

        
        Envio local1 = new EnvioLocal("L001", "Ana Garcia", 15.50, 50);
        Envio local2 = new EnvioLocal("L002", "Beto Perez", 20.00, 150);

        
        Envio internacional1 = new EnvioInternacional("I001", "Carla Soto", 50.00, 10.50);
        Envio internacional2 = new EnvioInternacional("I002", "David Velez", 100.00, 25.75);

        
        gestor.agregarEnvio(local1);
        gestor.agregarEnvio(local2);
        gestor.agregarEnvio(internacional1);
        gestor.agregarEnvio(internacional2);

        System.out.println("\n--- LISTADO DE ENVÍOS Y CÁLCULO DE COSTOS ---\n");

        double costoTotalGeneral = 0.0;
        
        
        for (int i = 0; i < gestor.getContadorEnvios(); i++) {
            Envio e = gestor.getEnvios()[i];

            
            System.out.println("Detalles -> " + e.obtenerDetalles());

            
            double costoTotal = e.calcularCostoTotal();
            System.out.println("Costo Total: " + String.format("%.2f", costoTotal) + "\n");
            
            costoTotalGeneral += costoTotal;
        }

        System.out.println("----------------------------------------------");
        System.out.println("Costo Total General de todos los envíos: " + String.format("%.2f", costoTotalGeneral));
        System.out.println("----------------------------------------------");
    }
}

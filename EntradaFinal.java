public class EntradaFinal extends Entrada{
    String estadio;
    int capacidadEstadio;

    public EntradaFinal(String nombreComprador, String partido, double precioBase, boolean vip, String estadio, int capacidadEstadio) {
        super(nombreComprador, partido, precioBase, vip);
        this.estadio = estadio;
        this.capacidadEstadio = capacidadEstadio;
    }

    public void mostrarInfoCompleta() {
        System.out.println("========================");
        System.out.println("   ENTRADA FINAL MUNDIAL");
        System.out.println("========================");
        mostrarDatosBasicos();
        System.out.println("Estadio: " + estadio);
        System.out.println("Capacidad: " + capacidadEstadio);
        System.out.println("Precio final: $" + calcularPrecioFinal());
        System.out.println("========================");
    }

    public String categoriaPorCapacidad() {
        if (capacidadEstadio >= 80000) {
            return "Mega Estadio";
        } else if (capacidadEstadio >= 50000) {
            return "Estadio Grande";
        } else {
            return "Estadio Mediano";
        }
    }

}
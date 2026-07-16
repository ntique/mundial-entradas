public class Entrada {
    
    String nombreComprador;
    String partido;
    double precioBase;
    boolean vip;

    public Entrada(String nombreComprador, String partido, double precioBase, boolean vip) {
        this.nombreComprador = nombreComprador;
        this.partido = partido;
        this.precioBase = precioBase;
        this.vip = vip;
    }

    public void mostrarDatosBasicos() {
        System.out.println("Comprador: " + nombreComprador);
        System.out.println("Partido: " + partido);
        System.out.println("Precio base: $" + precioBase);
    }

    public double calcularPrecioFinal() {
        if (vip) {
            return precioBase * 1.5;
        } else {
            return precioBase;
        }
    }

    public boolean puedeComprar(int edad, boolean tieneCupo) {
        return edad >= 18 && tieneCupo;
    } 
    
}

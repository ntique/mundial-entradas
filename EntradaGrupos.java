public class EntradaGrupos extends Entrada{
    String grupo;
    int numeroJornada;

    public EntradaGrupos(String nombreComprador, String partido, double precioBase, boolean vip, String grupo, int numeroJornada) {
        super(nombreComprador, partido, precioBase, vip);
        this.grupo = grupo;
        this.numeroJornada = numeroJornada;
    }

    public void mostrarInfoCompleta() {
        System.out.println("========================");
        System.out.println("   ENTRADA FASE DE GRUPOS");
        System.out.println("========================");
        mostrarDatosBasicos();
        System.out.println("Grupo: " + grupo);
        System.out.println("Jornada: " + numeroJornada);
        System.out.println("Precio final: $" + calcularPrecioFinal());
        System.out.println("========================");
    }

    public double aplicarDescuentoJornada1() {
        if (numeroJornada == 1) {
            return calcularPrecioFinal() * 0.9;
        } else {
            return calcularPrecioFinal();
        }
    }
}

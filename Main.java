public class Main {
    public static void main(String[] args) {
        EntradaFinal final1 = new EntradaFinal("Carlos Ramirez", "Final Mundial", 500000, true, "Estadio Azteca", 87000);
        EntradaGrupos grupo1 = new EntradaGrupos("Ana Torres", "Colombia vs Brasil", 150000, false, "Grupo A", 1);
        EntradaGrupos grupo2 = new EntradaGrupos("Luis Mendoza", "Argentina vs Francia", 180000, true, "Grupo B", 3);

        final1.mostrarInfoCompleta();
        System.out.println("Categoría: " + final1.categoriaPorCapacidad());
        System.out.println("¿Puede comprar? " + final1.puedeComprar(25, true));

        System.out.println();

        grupo1.mostrarInfoCompleta();
        System.out.println("Precio con descuento jornada 1: $" + grupo1.aplicarDescuentoJornada1());

        System.out.println();

        grupo2.mostrarInfoCompleta();
        System.out.println("Precio con descuento jornada 1: $" + grupo2.aplicarDescuentoJornada1());
    }
}

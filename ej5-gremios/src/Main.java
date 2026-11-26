public class Main {
    public static void main(String[] args) {
        Gremio dragones = new Gremio("Dragones de Hierro");
        Gremio arcanos = new Gremio("Círculo Arcano");

        System.out.println("== Reclutamiento ==");
        dragones.reclutarGuerrero("Ragnar", "El Rojo", 70, 12, 5);
        dragones.reclutarMago("Elara", "La Sabia", 300);
        arcanos.reclutarGuerrero("Brom", "Puño de Piedra", 90, 3, 4);
        arcanos.reclutarMago("Zed", "Sombra", 250);

        System.out.println("\n== Todos los gremios comparten la misma instancia del gestor ==");
        System.out.println("  ¿Misma instancia? " + (GestorHeroes.getInstancia() == GestorHeroes.getInstancia()));

        System.out.println("\n== Mejor guerrero ==");
        GestorHeroes.getInstancia().consultarMejorGuerrero()
                .ifPresent(g -> System.out.println("  " + g));

        System.out.println("\n== Reporte ==");
        System.out.print(GestorHeroes.getInstancia().generarReporteBatalla());
    }
}

public class Main {
    public static void main(String[] args) {
        Sensor temperatura = new SensorTemperatura("Piso 1");
        Sensor humedad = new SensorHumedad("Piso 1");
        Sensor co2 = new SensorCO2("Sala de reuniones");
        Sensor luz = new SensorLuminosidad("Hall");

        PanelPrincipal principal = new PanelPrincipal();
        PanelAlertas alertas = new PanelAlertas();
        alertas.definirUmbral("Temperatura", 28);
        alertas.definirUmbral("CO2", 1000);
        RegistroConsola consola = new RegistroConsola();

        // Suscripciones: cada sensor puede tener distintos paneles asociados.
        for (Sensor s : new Sensor[]{temperatura, humedad, co2, luz}) {
            s.agregarObservador(principal);
            s.agregarObservador(consola);
        }
        temperatura.agregarObservador(alertas);
        co2.agregarObservador(alertas);

        System.out.println("== Nuevas lecturas ==");
        temperatura.registrarValor(24.5);
        co2.registrarValor(1200);

        System.out.println("\n== El usuario desactiva el registro de consola para la temperatura ==");
        temperatura.quitarObservador(consola);
        temperatura.registrarValor(30.2);

        System.out.println("\n== El usuario lo vuelve a activar ==");
        temperatura.agregarObservador(consola);
        temperatura.registrarValor(26.0);
        luz.registrarValor(540);
        humedad.registrarValor(61);
    }
}

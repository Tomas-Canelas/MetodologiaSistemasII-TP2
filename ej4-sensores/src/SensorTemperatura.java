public class SensorTemperatura extends Sensor {
    public SensorTemperatura(String ubicacion) { super(ubicacion); }
    @Override public String getVariable() { return "Temperatura"; }
    @Override public String getUnidad() { return "°C"; }
}

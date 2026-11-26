public class SensorHumedad extends Sensor {
    public SensorHumedad(String ubicacion) { super(ubicacion); }
    @Override public String getVariable() { return "Humedad"; }
    @Override public String getUnidad() { return "%"; }
}

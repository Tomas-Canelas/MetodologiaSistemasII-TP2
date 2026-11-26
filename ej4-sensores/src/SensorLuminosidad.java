public class SensorLuminosidad extends Sensor {
    public SensorLuminosidad(String ubicacion) { super(ubicacion); }
    @Override public String getVariable() { return "Luminosidad"; }
    @Override public String getUnidad() { return "lux"; }
}

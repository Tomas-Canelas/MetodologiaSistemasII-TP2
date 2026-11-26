public class SensorCO2 extends Sensor {
    public SensorCO2(String ubicacion) { super(ubicacion); }
    @Override public String getVariable() { return "CO2"; }
    @Override public String getUnidad() { return "ppm"; }
}

package accesorios;

import vehiculo.Vehiculo;

public class SensorDeparqueo extends Accesorio {
    Vehiculo vehiculo;

    public SensorDeparqueo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    
    public String getDescripcion() {
        return vehiculo.getDescripcion() + ", Sensor de parqueo";
    }

   
    public double costo() {
        return vehiculo.costo() + 150000;
    }}
package accesorios;

import vehiculo.Vehiculo;

public class Alarma2Controles extends Accesorio {
    Vehiculo vehiculo;

    public Alarma2Controles(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    
    public String getDescripcion() {
        return vehiculo.getDescripcion() + ", con Alarmas matrix general 2 controles";
    }

   
    public double costo() {
        return vehiculo.costo() + 205000;
    }}

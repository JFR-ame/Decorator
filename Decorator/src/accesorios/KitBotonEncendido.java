package accesorios;

import vehiculo.Vehiculo;

public class KitBotonEncendido extends Accesorio {
    Vehiculo vehiculo;

    public KitBotonEncendido(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    
    public String getDescripcion() {
        return vehiculo.getDescripcion() + ", Kit Boton encendido + alarma + 2 controles tipo disparador";
    }

   
    public double costo() {
        return vehiculo.costo() + 1500000;
    }}
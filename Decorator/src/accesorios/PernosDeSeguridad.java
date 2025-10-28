package accesorios;

import vehiculo.Vehiculo;

public class PernosDeSeguridad extends Accesorio {
    Vehiculo vehiculo;

    public PernosDeSeguridad(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    
    public String getDescripcion() {
        return vehiculo.getDescripcion() + ", Pernos de seguridad";
    }

   
    public double costo() {
        return vehiculo.costo() + 156100;
    }}
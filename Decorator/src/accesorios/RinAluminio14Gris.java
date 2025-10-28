package accesorios;

import vehiculo.Vehiculo;

public class RinAluminio14Gris extends Accesorio {
    Vehiculo vehiculo;

    public RinAluminio14Gris(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    
    public String getDescripcion() {
        return vehiculo.getDescripcion() + ", Rin aluminio 14 gris";
    }

   
    public double costo() {
        return vehiculo.costo() + 500000;
    }}
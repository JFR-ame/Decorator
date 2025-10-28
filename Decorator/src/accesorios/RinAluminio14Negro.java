package accesorios;

import vehiculo.Vehiculo;

public class RinAluminio14Negro extends Accesorio {
    Vehiculo vehiculo;

    public RinAluminio14Negro(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    
    public String getDescripcion() {
        return vehiculo.getDescripcion() + ", Rin aluminio 14 negro";
    }

   
    public double costo() {
        return vehiculo.costo() + 500000;
    }}
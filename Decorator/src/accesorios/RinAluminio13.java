package accesorios;

import vehiculo.Vehiculo;

public class RinAluminio13 extends Accesorio {
    Vehiculo vehiculo;

    public RinAluminio13(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    
    public String getDescripcion() {
        return vehiculo.getDescripcion() + ", Rin aluminio 13";
    }

   
    public double costo() {
        return vehiculo.costo() + 350000;
    }}
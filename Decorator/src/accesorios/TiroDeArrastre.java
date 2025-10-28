package accesorios;

import vehiculo.Vehiculo;

public class TiroDeArrastre extends Accesorio {
    Vehiculo vehiculo;

    public TiroDeArrastre(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    
    public String getDescripcion() {
        return vehiculo.getDescripcion() + ", Tiro de arrastre";
    }

   
    public double costo() {
        return vehiculo.costo() + 150000;
    }}
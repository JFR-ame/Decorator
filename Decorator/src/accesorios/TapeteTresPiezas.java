package accesorios;

import vehiculo.Vehiculo;

public class TapeteTresPiezas extends Accesorio {
    Vehiculo vehiculo;

    public TapeteTresPiezas(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    
    public String getDescripcion() {
        return vehiculo.getDescripcion() + ", Tapete de tres piezas";
    }

   
    public double costo() {
        return vehiculo.costo() + 150000;
    }}
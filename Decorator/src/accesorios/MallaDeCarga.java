package accesorios;

import vehiculo.Vehiculo;

public class MallaDeCarga extends Accesorio {
    Vehiculo vehiculo;

    public MallaDeCarga(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    
    public String getDescripcion() {
        return vehiculo.getDescripcion() + ", con Cámara de reversa";
    }

   
    public double costo() {
        return vehiculo.costo() + 110000;
    }
}
package accesorios;

import vehiculo.Vehiculo;

public class PortaBicicletas extends Accesorio {
    Vehiculo vehiculo;

    public PortaBicicletas(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    
    public String getDescripcion() {
        return vehiculo.getDescripcion() + ", Porta bicicletas";
    }

   
    public double costo() {
        return vehiculo.costo() + 910000;
    }}
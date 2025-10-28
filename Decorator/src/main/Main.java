package main;

import vehiculo.*;
import accesorios.*;

public class Main{
    public static void main(String[] args) {
        Vehiculo miVehiculo = new ZenithAT();
        miVehiculo = new RinAluminio14Negro(miVehiculo);
        miVehiculo = new PernosDeSeguridad(miVehiculo);
        miVehiculo = new SensorDeparqueo(miVehiculo);

        System.out.println(miVehiculo.getDescripcion());
        System.out.println("Costo total: $" + miVehiculo.costo());
    }
}
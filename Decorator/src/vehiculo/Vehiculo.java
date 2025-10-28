package vehiculo;

//Clase abstracta base
public abstract class Vehiculo {
 protected String descripcion = "Vehículo genérico";

 public String getDescripcion() {
     return descripcion;
 }

 public abstract double costo();
}

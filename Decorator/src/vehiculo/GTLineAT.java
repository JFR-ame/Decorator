package vehiculo;

public class GTLineAT extends Vehiculo {
    public GTLineAT() {
        descripcion = "Kia Picanto GT Line AT";
    }

    @Override
    public double costo() {
        return 62000;
    }
}
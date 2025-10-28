package vehiculo;

public class VibrantMT extends Vehiculo {
    public VibrantMT() {
        descripcion = "Kia Picanto Vibrant MT";
    }

    @Override
    public double costo() {
        return 50000; // precio base en miles o unidad que definas
    }
}
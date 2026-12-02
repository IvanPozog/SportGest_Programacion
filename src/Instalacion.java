
public class Instalacion {
//CONSTANTES    

    private final double IVA = 1.21;
//ATRIBUTOS
    private String nombre;

    private enum Tipo {
        PADEL,
        TENIS,
        FUTBOL
    }
    private Tipo tipo;
    private double precio;
    private boolean disponibilidad;
    private static int numeroInstalaciones;

    public Instalacion(String nombre, Tipo tipo, double precio, boolean disponibilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.disponibilidad = disponibilidad;
        numeroInstalaciones++;
    }

    public void mostrarInformacion() {
        System.out.println("");
    }

    public double calcularPrecio(int horas) {
        double pago = precio * horas;
        return pago;
    }

    public boolean cambiarDisponibilidad(boolean disponible) {
        return disponible;

    }

    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }

    @Override
    public String toString() {
        return "Instalacion: "
                + "nombre= " + nombre
                + ", precio= " + precio
                + ", disponibilidad= " + disponibilidad;

    }
}

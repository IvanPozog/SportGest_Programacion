
public class Instalacion {
//CONSTANTES    

    private final double IVA = 1.21;
//ATRIBUTOS
    private String nombre;

    public enum Tipo {
        PADEL,
        TENIS,
        FUTBOL
    }
    private Tipo tipo;
    private double precio;
    private boolean disponibilidad;
    private static int numeroInstalaciones;

    //CONSTRUCTORES
    public Instalacion(String nombre, Tipo tipo, double precio, boolean disponibilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.disponibilidad = disponibilidad;
        numeroInstalaciones++;
    }
    public Instalacion(String nombre, Tipo tipo, double precio){
        this(nombre, tipo, precio, true);
    }
    public Instalacion(Instalacion otra){
        this(otra.nombre, otra.tipo, otra.precio, otra.disponibilidad);
    }
    //GETTERS
    public String getNombre(){
        return nombre;
    }
    
    public Tipo getTipo(){
        return tipo;
    }
    
    public double getPrecio(){
        return precio;
    }
    
    
    public boolean getDisponibilidad(){
        return disponibilidad;
    }
    
    //SETTERS
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setDisponibilidad(boolean disponibilidad){
        this.disponibilidad = disponibilidad;
    }
    public void setPrecio(double precio2){
        if (precio2 > 0 ){
            precio = precio2;
        }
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

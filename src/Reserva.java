
import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {

    //ATRIBUTOS
    private String codigo; //Identificador reserva
    private String nombreCliente; //Nombre usuario
    private Instalacion instalacion; //Instalacion reservada
    private LocalDate fecha; //Dia reserva
    private LocalTime horaInicio; //Hora comienzo
    private int duracion; //Duracion horas

    //CONSTRUCTOR
    public Reserva(String codigo, String nombreCliente, Instalacion instalacion, LocalDate fecha, LocalTime horaInicio, int duracion) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
    }

    //METODOS
    public double calcularPrecio() {
        double precioPagar = duracion * instalacion.getPrecio();
        return precioPagar;
    }

    public void mostrarInformacion() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombreCliente);
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora de inicio: " + horaInicio);
        System.out.println("Duracion: " + duracion);
    }

    public void getHoraFin() {
        LocalTime horaFin = horaInicio.plusHours(duracion);
        System.out.println("Hora final: " + horaFin);
    }
}

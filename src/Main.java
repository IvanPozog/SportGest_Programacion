
public class Main {

    public static void main(String[] args) {

        Instalacion padel1 = new Instalacion("Pista 1", Instalacion.Tipo.PADEL, 12.0);
        Instalacion padel2 = new Instalacion(padel1);

        System.out.println(padel1);
        System.out.println(padel2);

        padel2.setNombre("Pista 2");
        padel2.setPrecio(15.0);

        System.out.println(padel1);
        System.out.println(padel2);

    }

}

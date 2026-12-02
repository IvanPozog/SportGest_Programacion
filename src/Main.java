
public class Main {
    public static void main(String[] args){
        Instalacion ins1 = new Instalacion("Pista P1", Instalacion.Tipo.PADEL, 2.5, true);
        Instalacion ins2 = new Instalacion("Pista T1", Instalacion.Tipo.TENIS, 3, false);
        Instalacion ins3 = new Instalacion("Pista F1", Instalacion.Tipo.FUTBOL, 4, true);
        System.out.println(ins1);
        System.out.println(ins2);
        System.out.println(ins3);
        System.out.println(Instalacion.getNumeroInstalaciones());
        
    }
}

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PacienteMascota {
    private String nombreMascota;
    private Especie especie;
    private int pesoIdeal;
    private String nombreDuenio;
    LocalDate fechaProximaVacuna;
    private static String nombreRedVeterinaria = "VetPlus";

    public PacienteMascota(String nombreMascota, Especie especie, int pesoideal, String nombreDuenioo, LocalDate fechaVacuna) {
        this.nombreMascota = nombreMascota;
        this.especie = especie;
        this.pesoIdeal = pesoideal;
        this.nombreDuenio = nombreDuenioo;
        this.fechaProximaVacuna = fechaVacuna;
    }

    public String getNombreMascota() {
        return nombreMascota;
    }

    public String getNombreDuenio() {
        return nombreDuenio;
    }

    public int DiasParaVacuna() {
        long dias = ChronoUnit.DAYS.between(LocalDate.now(), this.fechaProximaVacuna);
        int restantes = (int) dias;
        return restantes;
    }

    public static void ActualizarNombreRed(String nuevoNombre) {
        nombreRedVeterinaria = nuevoNombre;
    }

}

/**
 * =============================================================================
 * CLASE Pelicula - HERENCIA de MaterialBibliografico
 * Principios: HERENCIA, POLIMORFISMO, ENCAPSULAMIENTO
 * =============================================================================
 */
public class Pelicula extends MaterialBibliografico {

    private static final int DIAS_PRESTAMO = 3;
    private static final double MULTA_POR_DIA = 1000;

    private int duracionMinutos;
    private String director;

    public Pelicula(int codigo, String titulo, int duracionMinutos, String director) {
        super(codigo, titulo);
        this.duracionMinutos = duracionMinutos;
        this.director = director;
    }

    public int getDuracionMinutos() { return duracionMinutos; }
    public String getDirector() { return director; }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * MULTA_POR_DIA;
    }

    @Override
    public String mostrarInformacion() {
        return String.format("[PELÍCULA] %d - %s | %s | %d min | Préstamo: %d días",
                getCodigo(), getTitulo(), director, duracionMinutos, DIAS_PRESTAMO);
    }
}

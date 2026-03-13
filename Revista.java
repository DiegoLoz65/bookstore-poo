/**
 * =============================================================================
 * CLASE Revista - HERENCIA de MaterialBibliografico
 * Principios: HERENCIA, POLIMORFISMO, ENCAPSULAMIENTO
 * =============================================================================
 */
public class Revista extends MaterialBibliografico {

    private static final int DIAS_PRESTAMO = 7;
    private static final double MULTA_POR_DIA = 300;

    private String periodicidad;  // "mensual", "semanal"
    private int numeroEdicion;

    public Revista(int codigo, String titulo, String periodicidad, int numeroEdicion) {
        super(codigo, titulo);
        this.periodicidad = periodicidad;
        this.numeroEdicion = numeroEdicion;
    }

    public String getPeriodicidad() { return periodicidad; }
    public int getNumeroEdicion() { return numeroEdicion; }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * MULTA_POR_DIA;
    }

    @Override
    public String mostrarInformacion() {
        return String.format("[REVISTA] %d - %s | %s | Ed. #%d | Préstamo: %d días",
                getCodigo(), getTitulo(), periodicidad, numeroEdicion, DIAS_PRESTAMO);
    }
}

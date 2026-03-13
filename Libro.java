/**
 * =============================================================================
 * CLASE Libro - HERENCIA de MaterialBibliografico
 * Principios: HERENCIA, POLIMORFISMO, ENCAPSULAMIENTO
 * =============================================================================
 */
public class Libro extends MaterialBibliografico {

    private static final int DIAS_PRESTAMO = 14;
    private static final double MULTA_POR_DIA = 500;

    private int numeroPaginas;
    private String autor;

    public Libro(int codigo, String titulo, int numeroPaginas, String autor) {
        super(codigo, titulo);
        this.numeroPaginas = numeroPaginas;
        this.autor = autor;
    }

    public int getNumeroPaginas() { return numeroPaginas; }
    public String getAutor() { return autor; }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * MULTA_POR_DIA;
    }

    @Override
    public String mostrarInformacion() {
        return String.format("[LIBRO] %d - %s | %s | %d págs. | Préstamo: %d días",
                getCodigo(), getTitulo(), autor, numeroPaginas, DIAS_PRESTAMO);
    }
}

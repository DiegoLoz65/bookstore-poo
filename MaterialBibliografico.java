/**
 * =============================================================================
 * CLASE ABSTRACTA MaterialBibliografico
 * Principios: ABSTRACCIÓN + ENCAPSULAMIENTO
 * =============================================================================
 * - No se pueden crear instancias directas (es abstracta)
 * - Método abstracto: calcularMulta() - cada subclase lo implementa
 * - Atributos privados: encapsulamiento
 * 
 * 
 * 
 */
public abstract class MaterialBibliografico {

    private int codigo;
    private String titulo;
    private boolean prestado;

    public MaterialBibliografico(int codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.prestado = false;
    }

    // Getters y setters (encapsulamiento)
    public int getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public boolean isPrestado() { return prestado; }
    public void setPrestado(boolean prestado) { this.prestado = prestado; }

    /**
     * MÉTODO ABSTRACTO: cada subclase debe implementarlo.
     * Calcula la multa según los días de retraso y las reglas del tipo de material.
     */
    public abstract double calcularMulta(int diasRetraso);

    /**
     * MÉTODO POLIMÓRFICO: cada subclase lo sobrescribe para mostrar su info específica.
     */
    public abstract String mostrarInformacion();
}

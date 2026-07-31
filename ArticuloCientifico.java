public class ArticuloCientifico {

    // Atributos
    private String titulo;
    private String autor;
    private String[] palabrasClaves;
    private String publicacion;
    private int anio;
    private String resumen;

    // Primer constructor
    public ArticuloCientifico(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    // Segundo constructor
    public ArticuloCientifico(String titulo, String autor,
                              String[] palabrasClaves,
                              String publicacion,
                              int anio) {

        this(titulo, autor); // Llama al primer constructor

        this.palabrasClaves = palabrasClaves;
        this.publicacion = publicacion;
        this.anio = anio;
    }

    // Tercer constructor
    public ArticuloCientifico(String titulo, String autor,
                              String[] palabrasClaves,
                              String publicacion,
                              int anio,
                              String resumen) {

        this(titulo, autor, palabrasClaves, publicacion, anio); // Llama al segundo constructor

        this.resumen = resumen;
    }

    // Método para imprimir los datos
    public void imprimir() {

        System.out.println("===== ARTÍCULO CIENTÍFICO =====");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);

        System.out.println("Palabras clave:");
        for (String palabra : palabrasClaves) {
            System.out.println("- " + palabra);
        }

        System.out.println("Publicación: " + publicacion);
        System.out.println("Año: " + anio);
        System.out.println("Resumen: " + resumen);
    }

    // Método principal
    public static void main(String[] args) {

        String[] palabras = {
                "Física",
                "Espacio",
                "Tiempo"
        };

        ArticuloCientifico articulo = new ArticuloCientifico(
                "La teoría especial de la relatividad",
                "Albert Einstein",
                palabras,
                "Anales de Física",
                1913,
                "Las leyes de la física son las mismas en todos los sistemas de referencia inerciales."
        );

        articulo.imprimir();
    }
}
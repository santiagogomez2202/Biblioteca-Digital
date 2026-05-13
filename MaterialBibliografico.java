import java.io.Serializable;
public abstract class MaterialBibliografico implements Serializable {

    private String titulo;
    private String autor;
    private int isbn;
    private int copiasTotales;
    private int copiasDisponibles;

    // Constructor Principal
    public MaterialBibliografico (String titulo, String autor, int isbn, int copiasTotales) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.copiasTotales = copiasTotales;
        this.copiasDisponibles = copiasTotales;
    }

    // Constructores sobrecargados que llaman al principal usando 'this'
    public MaterialBibliografico(String titulo, String autor, int isbn) {
        this(titulo, autor, isbn, 0);
    }

    public MaterialBibliografico(String titulo, String autor) {
        this(titulo, autor, 0, 0);
    }

    // Getters y Setters necesarios
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getIsbn() { return isbn; }
    public int getCopiasTotales() { return copiasTotales; }
    public int getCopiasDisponibles() { return copiasDisponibles; }

    public boolean hayDisponibles() {
        return copiasDisponibles > 0;
    }

    public void prestar() {
        if (copiasDisponibles > 0) {
            copiasDisponibles--;
        }
    }

    public void devolver() {
        if (copiasDisponibles < copiasTotales) {
            copiasDisponibles++;
        }
    }

    // Al ser un método abstracto, obligamos a las subclases a implementarlo.
    // Esto elimina la necesidad de lanzar la excepción 'UnsupportedOperationException'.
    public abstract String mostrarInformacion();
}

// Las clases hijas no deben ser 'public' si están en el mismo archivo que MaterialBibliografico.
class Libro extends MaterialBibliografico implements Serializable {
    private int paginas;

    public Libro(String titulo, String autor, int isbn, int copiasTotales, int paginas) {
        super(titulo, autor, isbn, copiasTotales);
        this.paginas = paginas;
    }

    public int getPaginas() { return paginas; }
    public void setPaginas(int paginas) { this.paginas = paginas; }

    @Override
    public String mostrarInformacion() {
        return "Libro: " + getTitulo() + " - " + getAutor() + " - " + paginas + " páginas";
    }
}

class Comic extends MaterialBibliografico implements Serializable {
    private String editorial;
    private int numeroTomo;

    // Ajusté el constructor para que pida ISBN y Copias si deseas mantener consistencia
    public Comic(String titulo, String autor, int isbn, int copiasTotales, String editorial, int numeroTomo) {
        super(titulo, autor, isbn, copiasTotales);
        this.editorial = editorial;
        this.numeroTomo = numeroTomo;
    }

    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }
    public int getNumeroTomo() { return numeroTomo; }
    public void setNumeroTomo(int numeroTomo) { this.numeroTomo = numeroTomo; }

    @Override
    public String mostrarInformacion() {
        return "Comic: " + getTitulo() + " - " + getAutor() + " - " + editorial + " - Tomo: " + numeroTomo;
    }
}

class Revista extends MaterialBibliografico implements Serializable {
    private int fechasPublicacion;
    
    public Revista(String titulo, String autor, int isbn, int copiasTotales, int fechasPublicacion) {
        super(titulo, autor, isbn, copiasTotales); 
        this.fechasPublicacion = fechasPublicacion;
    }

    public void setFechasPublicacion(int fechasPublicacion) { this.fechasPublicacion = fechasPublicacion; }
    public int getFechasPublicacion() { return fechasPublicacion; }

    @Override
    public String mostrarInformacion() {
        return "Revista: " + getTitulo() + " - " + getAutor() + " - Edición: " + fechasPublicacion;
    }
}
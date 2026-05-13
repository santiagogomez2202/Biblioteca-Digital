import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class Archivo {

    private List<Libro> libros;
    private final String archivoLibros = "libros.dat";
    private List<Comic> comics;
    private final String archivoComics = "comics.dat";
    private List<Revista> revistas;
    private final String archivoRevistas = "revistas.dat";

    public Archivo() {
        // Al cargar, nos aseguramos de que las listas no sean null
        this.libros = cargarLibros();
        this.comics = cargarComics();
        this.revistas = cargarRevistas();
    }

    // --- MÉTODOS PARA LIBROS ---
    public void agregarLibro(Libro libro) {
        this.libros.add(libro);
        guardarLibros();
    }

    public void guardarLibros() { // Corregido el nombre a plural para consistencia
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivoLibros))) {
            oos.writeObject(this.libros);
        } catch (IOException e) {
            System.err.println("Error al guardar libros: " + e.getMessage());
        }
    }


    public List<Libro> cargarLibros() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivoLibros))) {
            return (List<Libro>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
      
    public List<Libro> getLibros1() {
        return libros;
    }

    // -- MÉTODOS PARA COMICS ---
    public void agregarComic(Comic comic) {
        this.comics.add(comic);
        guardarComics();
    }

    public void guardarComics() { 
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivoComics))) {
            oos.writeObject(this.comics);
        } catch (IOException e) {
            System.err.println("Error al guardar comics: " + e.getMessage());
        }
    }
    
  
    private List<Comic> cargarComics() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivoComics))) {
            return (List<Comic>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
 public List<Comic> getComics1() {
        return comics;
    }
    // --- MÉTODOS PARA REVISTAS ---
    public void agregarRevista(Revista revista) {
        this.revistas.add(revista);
        guardarRevistas();
    }

    public void guardarRevistas() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivoRevistas))) {
            oos.writeObject(this.revistas);
        } catch (IOException e) {
            System.err.println("Error al guardar revistas: " + e.getMessage());
        }
    }

    
    private List<Revista> cargarRevistas() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivoRevistas))) {
            return (List<Revista>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
  
   
     public List<Revista> getRevistas1() {
        return revistas;
    }

    // Getters para que la VentanaPrincipal pueda obtener las listas y llenar las tablas
    public List<Libro> getLibros() { return libros; }
    public List<Comic> getComics() { return comics; }
    public List<Revista> getRevistas() { return revistas; }
    
}

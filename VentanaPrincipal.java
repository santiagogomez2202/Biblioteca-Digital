import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class VentanaPrincipal extends JFrame {
    // Instancia de la clase Archivo para persistencia
    public Archivo archivoControlador = new Archivo();

    private JTextField txtTitulo, txtAutor, txtAño, txtISBN, txtCopiasTotales;
    private JTextField txtPaginas, txtTomo, txtEditorial, txtFecha;

    JButton btnGuardarL, btnGuardarC, btnGuardarR, btnEliminar, btnLimpiar, btnCargar;

    JTable tabla;
    DefaultTableModel modelo;
    JScrollPane scroll;

    public VentanaPrincipal() {
        setTitle("Sistema de Biblioteca UDG");
        setSize(1080, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel de entrada de datos (Ajustado el grid para que quepan todos)
        JPanel panel = new JPanel(new GridLayout(12, 2, 5, 5));
        
        panel.add(new JLabel(" Título:"));
        txtTitulo = new JTextField(); panel.add(txtTitulo);

        panel.add(new JLabel(" Autor:"));
        txtAutor = new JTextField(); panel.add(txtAutor);

        panel.add(new JLabel(" ISBN (Solo números):"));
        txtISBN = new JTextField(); panel.add(txtISBN);

        panel.add(new JLabel(" Año:"));
        txtAño = new JTextField(); panel.add(txtAño);

        panel.add(new JLabel(" Número de copias:"));
        txtCopiasTotales = new JTextField(); panel.add(txtCopiasTotales);

        panel.add(new JLabel(" Páginas (Libro):"));
        txtPaginas = new JTextField(); panel.add(txtPaginas);

        panel.add(new JLabel(" Tomo (Cómic):"));
        txtTomo = new JTextField(); panel.add(txtTomo);

        panel.add(new JLabel(" Editorial (Cómic):"));
        txtEditorial = new JTextField(); panel.add(txtEditorial);

        panel.add(new JLabel(" Fecha Edición (Revista):"));
        txtFecha = new JTextField(); panel.add(txtFecha);

        // Configuración de botones
        btnGuardarL = new JButton("Guardar Libro");
        btnGuardarL.setBackground(new Color(52, 152, 219));  // Color azul 
        btnGuardarL.setFont(new Font("Arial", Font.BOLD, 16)); // Fuente
        btnGuardarL.setCursor(new Cursor(Cursor.HAND_CURSOR));// Cursor tipo mano  

        btnGuardarC = new JButton("Guardar Cómic");
        btnGuardarC.setBackground(new Color(119, 221, 119));  // Color verde
        btnGuardarC.setFont(new Font("Arial", Font.BOLD, 16)); // Fuente
        btnGuardarC.setCursor(new Cursor(Cursor.HAND_CURSOR));// Cursor tipo mano 

        btnGuardarR = new JButton("Guardar Revista");
        btnGuardarR.setBackground(new Color(255, 179, 71));  // Color anaranjado
        btnGuardarR.setFont(new Font("Arial", Font.BOLD, 16)); // Fuente
        btnGuardarR.setCursor(new Cursor(Cursor.HAND_CURSOR));// Cursor tipo mano  

        btnLimpiar = new JButton("Limpiar Campos");
        btnLimpiar.setBackground(new Color(245, 245, 220));  // Color beige
        btnLimpiar.setFont(new Font("Arial", Font.BOLD, 16)); // Fuente
        btnLimpiar.setCursor(new Cursor(Cursor.HAND_CURSOR));// Cursor tipo mano 

        btnCargar = new JButton("Actualizar Tabla");
        btnCargar.setBackground(new Color(211, 211, 211));  // Color gris claro
        btnCargar.setFont(new Font("Arial", Font.BOLD, 16)); // Fuente
        btnCargar.setCursor(new Cursor(Cursor.HAND_CURSOR));// Cursor tipo mano 

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(new Color(231, 76, 60));  // Color rojo
        btnEliminar.setFont(new Font("Arial", Font.BOLD, 16)); // Fuente
        btnEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));// Cursor tipo mano 

        panel.add(btnGuardarL);
        
        panel.add(btnGuardarC);
        panel.add(btnGuardarR);
        panel.add(btnLimpiar);
        panel.add(btnCargar);
        panel.add(btnEliminar);

        add(panel, BorderLayout.NORTH);

        // Tabla
        modelo = new DefaultTableModel(new Object[]{"Tipo", "Título", "Autor", "ISBN", "Detalle Específico"}, 0);
        tabla = new JTable(modelo);
        scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);

        // --- EVENTOS ---

        btnGuardarL.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Libro libro = new Libro(
                        txtTitulo.getText(), 
                        txtAutor.getText(), 
                        Integer.parseInt(txtISBN.getText()), 
                        Integer.parseInt(txtCopiasTotales.getText()), 
                        Integer.parseInt(txtPaginas.getText())
                    );
                    archivoControlador.agregarLibro(libro);
                    JOptionPane.showMessageDialog(null, "Libro guardado");
                    cargarDatos();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Error: Revisa los campos numéricos (ISBN, Copias, Páginas)");
                }
            }
        });

        btnGuardarC.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Comic comic = new Comic(
                        txtTitulo.getText(), 
                        txtAutor.getText(), 
                        Integer.parseInt(txtISBN.getText()), 
                        Integer.parseInt(txtCopiasTotales.getText()), 
                        txtEditorial.getText(), 
                        Integer.parseInt(txtTomo.getText())
                    );
                    archivoControlador.agregarComic(comic);
                    JOptionPane.showMessageDialog(null, "Cómic guardado");
                    cargarDatos();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error en los datos del Cómic");
                }
            }
        });

        btnGuardarR.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Revista revista = new Revista(
                        txtTitulo.getText(), 
                        txtAutor.getText(), 
                        Integer.parseInt(txtISBN.getText()), 
                        Integer.parseInt(txtCopiasTotales.getText()), 
                        Integer.parseInt(txtFecha.getText())
                    );
                    archivoControlador.agregarRevista(revista);
                    JOptionPane.showMessageDialog(null, "Revista guardada");
                    cargarDatos();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error en los datos de la Revista");
                }
            }
        });

        btnLimpiar.addActionListener(e -> limpiarCampos());

        btnCargar.addActionListener(e -> cargarDatos());

        // Cargar datos al iniciar
        cargarDatos();
    }

    private void limpiarCampos() {
        txtTitulo.setText("");
        txtAutor.setText("");
        txtISBN.setText("");
        txtAño.setText("");
        txtCopiasTotales.setText("");
        txtPaginas.setText("");
        txtTomo.setText("");
        txtEditorial.setText("");
        txtFecha.setText("");
    }

   public void cargarDatos() {
    // Limpia el modelo de la tabla para empezar de cero
    modelo.setRowCount(0);

    // Cargamos Libros desde el archivo
    if (archivoControlador.getLibros() != null) {
        for (Libro l : archivoControlador.getLibros()) {
            modelo.addRow(new Object[]{"Libro", l.getTitulo(), l.getAutor(), l.getIsbn(), l.getPaginas() + " págs"});
        }
    }

    // Cargamos Comics
    if (archivoControlador.getComics() != null) {
        for (Comic c : archivoControlador.getComics()) {
            modelo.addRow(new Object[]{"Cómic", c.getTitulo(), c.getAutor(), c.getIsbn(), c.getEditorial()});
        }
    }

    // Cargamos Revistas
    if (archivoControlador.getRevistas() != null) {
        for (Revista r : archivoControlador.getRevistas()) {
            modelo.addRow(new Object[]{"Revista", r.getTitulo(), r.getAutor(), r.getIsbn(), r.getFechasPublicacion()});
        }
    }
}
}
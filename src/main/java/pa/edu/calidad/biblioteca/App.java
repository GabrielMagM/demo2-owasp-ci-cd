package pa.edu.calidad.biblioteca;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.text.StringSubstitutor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Aplicación sencilla de un gestor de biblioteca.
 *
 * Usa dos librerías externas:
 *  - Log4j        -> para guardar registros (logs) de lo que pasa en el sistema.
 *  - Commons Text -> para armar mensajes a partir de plantillas.
 *
 * El código propio está bien escrito; el riesgo viene de las VERSIONES
 * de esas librerías, que es justo lo que detecta OWASP Dependency-Check.
 */
public class App {

    private static final Logger LOG = LogManager.getLogger(App.class);

    public static void main(String[] args) {
        LOG.info("Iniciando el Gestor de Biblioteca...");

        List<Libro> catalogo = new ArrayList<>();
        catalogo.add(new Libro("Cien años de soledad", "Gabriel García Márquez", 1967));
        catalogo.add(new Libro("Clean Code", "Robert C. Martin", 2008));
        catalogo.add(new Libro("El Principito", "Antoine de Saint-Exupéry", 1943));
        catalogo.add(new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605));

        for (Libro libro : catalogo) {
            LOG.info("Libro registrado: {}", libro.titulo());
        }

        Map<String, String> datos = new HashMap<>();
        datos.put("usuario", "Estudiante de Calidad de Software");
        datos.put("total", String.valueOf(catalogo.size()));

        String plantilla = "Bienvenido, ${usuario}. El catálogo tiene ${total} libros disponibles.";
        String mensaje = new StringSubstitutor(datos).replace(plantilla);

        System.out.println();
        System.out.println("===============================================");
        System.out.println(mensaje);
        System.out.println("===============================================");
        for (Libro libro : catalogo) {
            System.out.printf(" - %s (%s, %d)%n", libro.titulo(), libro.autor(), libro.anio());
        }
        System.out.println();

        LOG.info("Gestor de Biblioteca finalizado correctamente.");
    }

    /** Representa un libro del catálogo. */
    static final class Libro {
        private final String titulo;
        private final String autor;
        private final int anio;

        Libro(String titulo, String autor, int anio) {
            this.titulo = titulo;
            this.autor = autor;
            this.anio = anio;
        }

        String titulo() { return titulo; }
        String autor() { return autor; }
        int anio() { return anio; }
    }
}

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class AlmacenamientoLocal implements Almacenamiento {
    private final Path carpeta = Path.of("archivos-locales");

    private Path ruta(String nombre) {
        if (nombre == null || nombre.isBlank() || nombre.contains("/") || nombre.contains("\\") || nombre.equals(".") || nombre.equals("..")) {
            throw new IllegalArgumentException("Nombre de archivo inválido");
        }
        return carpeta.resolve(nombre);
    }

    public void guardar(String nombre, String contenido) {
        try {
            Files.createDirectories(carpeta);
            Files.writeString(ruta(nombre), contenido);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo guardar el archivo", e);
        }
    }

    public String recuperar(String nombre) {
        try {
            return Files.readString(ruta(nombre));
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo recuperar el archivo", e);
        }
    }
}

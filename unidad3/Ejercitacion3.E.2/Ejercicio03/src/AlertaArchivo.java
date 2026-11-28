import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.io.IOException;

public class AlertaArchivo implements Alerta {
    public void enviar(String mensaje) {
        try { Files.writeString(Path.of("alertas.log"), mensaje + System.lineSeparator(), StandardOpenOption.CREATE, StandardOpenOption.APPEND); }
        catch (IOException e) { throw new IllegalStateException("No se pudo escribir el archivo", e); }
    }
}

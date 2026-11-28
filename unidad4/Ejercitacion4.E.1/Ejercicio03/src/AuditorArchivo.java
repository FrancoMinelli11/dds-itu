import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class AuditorArchivo implements ObservadorAuditoria {
    public void actualizar(String mensaje) {
        try {
            Files.writeString(Path.of("auditoria.log"), mensaje + System.lineSeparator(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            System.out.println("Evento guardado en auditoria.log");
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo escribir la auditoría", e);
        }
    }
}

import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Signature;
import java.util.Base64;
import java.util.UUID;

public class FirmaDigital {
    public static String firmar(String texto) {
        try {
            KeyPairGenerator generador = KeyPairGenerator.getInstance("RSA");
            generador.initialize(2048);
            KeyPair claves = generador.generateKeyPair();
            Signature firma = Signature.getInstance("SHA256withRSA");
            firma.initSign(claves.getPrivate());
            firma.update(texto.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(firma.sign());
        } catch (Exception e) { throw new IllegalStateException("Error de firma", e); }
    }
    public static String codigo() { return UUID.randomUUID().toString(); }
}

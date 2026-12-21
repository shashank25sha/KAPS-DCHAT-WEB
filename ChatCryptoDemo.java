import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * KAPS DCHAT WEB — Java educational demonstration.
 *
 * This is a reconstructed demo for documentation purposes, not recovered
 * original project source code. It illustrates message encoding and hashing.
 *
 * Note: Base64 is encoding, NOT encryption. SHA-256 hashes support integrity
 * checks, but a hash alone does not provide confidentiality or authentication.
 */
public class ChatCryptoDemo {

    public static String encodeMessage(String message) {
        return Base64.getEncoder().encodeToString(
                message.getBytes(StandardCharsets.UTF_8)
        );
    }

    public static String decodeMessage(String encodedMessage) {
        byte[] decoded = Base64.getDecoder().decode(encodedMessage);
        return new String(decoded, StandardCharsets.UTF_8);
    }

    public static String sha256(String message) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(message.getBytes(StandardCharsets.UTF_8));

            StringBuilder hex = new StringBuilder();
            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is unavailable", e);
        }
    }

    public static void main(String[] args) {
        String message = "Hello from KAPS DCHAT WEB!";

        String encoded = encodeMessage(message);
        String decoded = decodeMessage(encoded);
        String integrityHash = sha256(message);

        System.out.println("Original message: " + message);
        System.out.println("Base64 encoded:  " + encoded);
        System.out.println("Decoded message: " + decoded);
        System.out.println("SHA-256 hash:    " + integrityHash);
    System.out.println();
        System.out.println("Educational demo only; not production encryption.");
    }
}

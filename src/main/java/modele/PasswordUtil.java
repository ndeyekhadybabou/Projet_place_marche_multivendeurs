package modele;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

public class PasswordUtil {

    public static String genererSel() {
        return UUID.randomUUID().toString();
    }

    public static String hasher(String motDePasse, String sel) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            String aHasher = sel + motDePasse;
            byte[] hash = md.digest(aHasher.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean verifier(String motDePasseClair, String sel, String hashStocke) {
        return hasher(motDePasseClair, sel).equals(hashStocke);
    }
}
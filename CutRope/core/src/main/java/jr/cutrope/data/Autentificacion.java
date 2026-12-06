package jr.cutrope.data;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class Autentificacion {
    public static String hash(String pass, byte[] salt) throws NoSuchAlgorithmException {
            MessageDigest dig = MessageDigest.getInstance("SHA-256");
            dig.update(salt);
            byte[] hashcodificado = dig.digest(pass.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hashcodificado);
    }
}


package algorithm;

import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class Sha256Algorithm implements HashAlgorithm {
    @Override
    public String getName(){
        return "SHA256";
    }
    @Override
    public String hash(InputStream input) throws IOException {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] contents = input.readAllBytes();
            digest.update(contents);
            byte[] result = digest.digest();
            return HexFormat.of().formatHex(result);
        } catch (NoSuchAlgorithmException e){
            throw new IllegalStateException("SHA-256 not available", e);
        }
    }
}

package algorithm;

import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class Md5Algorithm implements HashAlgorithm {
    @Override
    public String getName(){
        return "MD5";
    }
    @Override
    public String hash(InputStream input) throws IOException {
        try {
            MessageDigest digest = MessageDigest.getInstance("MD5");
            byte[] buffer = new byte[8192];
            int count = input.read(buffer);
            while (count != -1) {
                digest.update(buffer, 0, count);
                count = input.read(buffer);
            }
            byte[] result = digest.digest();
            return HexFormat.of().formatHex(result);
        } catch (NoSuchAlgorithmException e){
            throw new IllegalStateException("MD5 not available", e);
        }
    }
}

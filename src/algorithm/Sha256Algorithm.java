package algorithm;

import java.io.InputStream;

public class Sha256Algorithm implements HashAlgorithm{
    @Override
    public String getName(){
        return "SHA256";
    }
    @Override
    public String hash(InputStream input){
        return "";
    }
}

package algorithm;

import java.io.InputStream;

public class Md5Algorithm implements HashAlgorithm{
    @Override
    public String getName(){
        return "MD5";
    }
    @Override
    public String hash(InputStream input){
        return "";
    }
}

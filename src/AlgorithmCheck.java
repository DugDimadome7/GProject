import algorithm.*;
import java.io.*;

public class AlgorithmCheck {
    public static void main(String[] args) throws IOException {
        HashAlgorithm algorithm = new Md5Algorithm();
        System.out.println(algorithm.hash(new ByteArrayInputStream("hello".getBytes())));
    }
}
import Mapping.*;
import algorithm.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        HashStore store = new HashMapping();

        store.put(new FileRecordTemp("essay.docx", "abc123", "SHA256", 500, 0));

        System.out.println(store.contains("essay.docx"));
        System.out.println(store.contains("photo.png"));
        System.out.println(store.get("essay.docx").getHash());

        HashAlgorithm sha = new Sha256Algorithm();
        System.out.println(sha.hash(new ByteArrayInputStream("hello".getBytes())));
    }
}
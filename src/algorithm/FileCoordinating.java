package algorithm;

import Mapping.FileRecordTemp;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileCoordinating{
    private final HashAlgorithm algorithm;
    private final HashStore store;

    public FileCoordinating(HashAlgorithm algorithm, HashStore store) {
        this.algorithm = algorithm;
        this.store = store;
    }

    // Takes user input for path from main, taking file name from path and storing it in hashmap.
    // Reads file data and hashes it using HashAlgorithm.
    // Turns the name and hash into a FileRecordTemp type to store the data and puts it in FileRecordTemp.
    public void pathFinder(Path input) throws IOException {
        String FileName = input.getFileName().toString();

        if (store.contains(FileName)) {
            System.out.println("File name already stored, rename file.\n");
        }

        else{
            String FileHash = algorithm.hash(Files.newInputStream(input));

            FileRecordTemp record = new FileRecordTemp(FileName, FileHash);

            store.put(record);
            System.out.println("File added successfully.\n");
        }

    }

    public void replaceFile(Path input) throws IOException {
        String ReplaceName = input.getFileName().toString();

        if (store.contains(ReplaceName)) {
            String ReplaceHash = algorithm.hash(Files.newInputStream(input));

            FileRecordTemp record = new FileRecordTemp(ReplaceName, ReplaceHash);

            store.put(record);
        }

        else {
            System.out.println("File not found, please retry.\n");
        }
    }
}
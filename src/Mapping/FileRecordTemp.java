package Mapping;

public class FileRecordTemp {
    private final String hash;
    private final String name;

    public FileRecordTemp(String name, String hash) {
        this.name = name;
        this.hash = hash;
    }

    public String getName() {
        return this.name;
    }

    public String getHash() {
        return this.hash;
    }
}

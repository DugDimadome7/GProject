package Mapping;

public class FileRecordTemp {
    private final String path;
    private final String hash;
    private final String algorithm;
    private final long size;
    private final long modified;

    public FileRecordTemp(String path, String hash, String algorithm,
                          long size, long modified) {
        this.path = path;
        this.hash = hash;
        this.algorithm = algorithm;
        this.size = size;
        this.modified = modified;
    }

    public String getPath(){
        return path;
    }

    public String getHash(){
        return hash;
    }

    public String getAlgorithm(){
        return algorithm;
    }

    public long getSize(){
        return size;
    }

    public long getModified(){
        return modified;
    }

}

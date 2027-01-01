package Mapping;

public interface HashStore {
    void put(FileRecordTemp record);
    boolean contains(String path);
    FileRecordTemp get(String path);
}

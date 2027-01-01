package Mapping;

import java.util.HashMap;
import java.util.Set;

public class HashMapping implements HashStore {
    private final HashMap<String, FileRecordTemp> FileData = new HashMap<>();

    private final HashMap<String, Set<String>> DupeCheck = new HashMap<>();

    public void put(FileRecordTemp record){
        FileData.put(record.getPath(), record);
    }

    public FileRecordTemp get(String path){
        return FileData.get(path);
    }

    public boolean contains(String path){
        return FileData.containsKey(path);
    }
}

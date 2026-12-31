package Mapping;

import java.util.HashMap;

public class HashMapping implements HashStore {
    private final HashMap<String, FileRecordTemp> FileData = new HashMap<>();

    public void put(FileRecordTemp record){
        FileData.put(record.getPath(), record);
    }

    public FileRecordTemp get(String path){
        return FileData.get(path);
    }

    public boolean contains (String path){
        return FileData.containsKey(path);
    }
}

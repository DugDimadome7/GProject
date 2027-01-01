package algorithm;

import Mapping.FileRecordTemp;

public interface HashStore {
    void put(FileRecordTemp record);
    
    boolean contains(String name);

    boolean hasHash(String hash);
    
    FileRecordTemp get(String name);
    
    void PrintAll();

    void ClearList(String areYouSure);
}

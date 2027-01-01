package algorithm;

import Mapping.FileRecordTemp;

import java.util.HashMap;

public class FileStorage implements HashStore{
    private final HashMap<String, FileRecordTemp> FileData = new HashMap<>();

    @Override
    public FileRecordTemp get(String name){
        return FileData.get(name);
    }

    @Override
    public void put(FileRecordTemp record) {
        String putName = record.getName();
        FileData.put(putName, record);
    }

    @Override
    //Returns true if HashMap contains hash value, use for dupe detection in main Dre.
    public boolean contains(String name){
        if (FileData.containsKey(name)) {
            return true;
        }

        else{
            return false;
            }
    }

    @Override
    public void PrintAll(){
        for (String i : FileData.keySet())
            System.out.println(i + "  :  " + FileData.get(i).getHash());
    }

    public void ClearList(String input){
        if (input.equals("y") || input.equals("Y")){
            FileData.clear();
        }
        else{
            System.out.println("Returning...\n");
        }
    }

    @Override
    public boolean hasHash(String input) {
        for (FileRecordTemp record : FileData.values())
            if (record.getHash().equals(input)) {
                System.out.println(input + " ,this hash is already stored.\n");
                return true;
            }

        System.out.println(input + " ,this hash isn't stored.\n");

        return false;
    }
}
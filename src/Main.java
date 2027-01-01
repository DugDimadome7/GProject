import algorithm.*;
import java.io.*;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        HashStore store = new FileStorage();

        HashAlgorithm sha = new Sha256Algorithm();

        FileCoordinating FileCoo = new FileCoordinating(sha, store);

        Scanner myObj = new Scanner(System.in);



        while (true) {
            System.out.println(
                    "  ____________________________________\n" +"//Enter number for action:            \\\\\n" +
                    "||------------------------------------||\n" +
                    "||1.Add a file to be hashed.          ||\n" +
                    "||2.Print all stored values.          ||\n" +
                    "||3.Check if a file is already stored.||\n" +
                    "||4.Check if a hash is stored.        ||\n"  +
                    "||5.Print certain stored files hash.  ||\n" +
                    "||6.Replace an existing file.         ||\n" +
                    "||7.Clear list.                       ||\n" +
                    "||8.Exit                              ||\n" +
                    "||------------------------------------||");

            String caseInput = myObj.nextLine();



            switch (caseInput) {
                case "1":
                    System.out.println("Enter file path: ");

                    Path input = Path.of(myObj.nextLine());

                    FileCoo.pathFinder(input);
                    break;

                case "2":
                    store.PrintAll();
                    break;

                case "3":
                    System.out.println("Enter full file name: ");

                    String InputFileName = myObj.nextLine();

                    if (store.contains(InputFileName))
                        System.out.println(InputFileName + " is already stored.");

                    else{
                        System.out.println(InputFileName + " cant be found.");
                    }
                    break;

                case "4":
                    System.out.println("Enter full file hash: ");

                    String InputFileHash = myObj.nextLine();

                    store.hasHash(InputFileHash);
                    break;

                case "5":
                    System.out.println("Enter full file name: ");

                    String FindFile = myObj.nextLine();

                    if (store.contains(FindFile)) {
                        System.out.println(store.get(FindFile).getHash());
                    }

                    else{
                        System.out.println("Cant find file.");
                    }
                    break;

                case"6":
                    System.out.println("Enter full file path: ");

                    Path ReplaceFileInput = Path.of(myObj.nextLine());

                    FileCoo.replaceFile(ReplaceFileInput);
                    break;

                case"7":
                    System.out.println("Are you sure, Y or N? ");

                    String areYouSure = myObj.nextLine();

                    store.ClearList(areYouSure);
                    break;

                case "8":
                    return;

                default:
                    System.out.println("Invalid input.\n");
                    break;
            }
        }
    }
}
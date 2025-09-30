package readability;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try{
            File file = new File(args[0]);
            StringBuilder text = new StringBuilder();
            Scanner scanner = new Scanner(file);
            while (scanner.hasNext()) {
                text.append(scanner.nextLine());
            }
            scanner.close();
            System.out.println("The text is: \n" + text);
            System.out.println();
            Reader.analyzer(text.toString());
            Scanner textScanner = new Scanner(System.in);
            System.out.print("Enter the score you want to calculate (ARI, FK, SMOG, CL, all): ");
            String optionCalculate = textScanner.next();
            System.out.println();
            switch (optionCalculate) {
                case "ARI":
                    Reader.ARI(text.toString());
                    break;
                case "FK":
                    Reader.FK(text.toString());
                    break;
                case "SMOG":
                    Reader.SMOG(text.toString());
                    break;
                case "CL":
                    Reader.CL(text.toString());
                    break;
                case "all":
                    Reader.ARI(text.toString());
                    Reader.FK(text.toString());
                    Reader.SMOG(text.toString());
                    Reader.CL(text.toString());
                    break;
                default:
                    System.out.println("No option selected");
                    break;
            }
        }catch (FileNotFoundException e){
            System.out.println("File not found");
        }
    }

}

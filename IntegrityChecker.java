import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.file.StandardOpenOption;

public class IntegrityChecker {
    public static void main (String [] args) throws IOException, NoSuchAlgorithmException{
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a FilePath: ");
        String path =scanner.nextLine();

        byte [] data = Files.readAllBytes(Path.of(path));
        System.out.println("File has "+ data.length + " bytes");

        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(data);

        StringBuilder hexString = new StringBuilder();
        for (byte b : hashBytes) {
            hexString.append(String.format("%02x",b));
        }
        String hash = hexString.toString();
        System.out.println("SHA-256: "+hash);

        System.out.println("1. Save baseLine 2. Check file: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
           Files.writeString(Path.of("baseline.txt"), hash);
           System.out.println("Baseline saved");

        } else if (choice.equals("2")) {
            if (!Files.exists(Path.of("baseline.txt"))) {
                System.out.println("No baseline yet. Choose 1 first. ");

            } else {

                String saved = Files.readString(Path.of("baseline.txt"));

                if (saved.equals(hash)) {
                    System.out.println("UNCHANGED");
                } else {
                    System.out.println("MODIFIED");
                }
            }
        }










    }
}

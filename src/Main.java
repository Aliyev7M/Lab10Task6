import java.io.*;
import java.net.URL;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter first 3 digits of your bank account: ");
        String userDigits = scanner.nextLine().trim();

        String urlString = "https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt";

        try {
            URL url = new URL(urlString);
            BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.startsWith(userDigits)) {

                    String bankNumber = line.substring(0, 3);

                    String bankName = line.substring(3).trim();

                    System.out.println("Bank Number: " + bankNumber);
                    System.out.println("Bank Name : " + bankName);

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("No bank found for digits: " + userDigits);
            }

        } catch (IOException e) {
            System.out.println("Error loading bank list: " + e.getMessage());
        }
    }
}
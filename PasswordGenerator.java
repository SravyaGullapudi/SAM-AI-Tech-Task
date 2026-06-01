import java.util.Scanner;
import java.util.Random;
public class PasswordGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        String chars =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%";
        System.out.print("Enter password length: ");
        int length = sc.nextInt();
        String password = "";
        for(int i = 0; i < length; i++) {
            int index = rand.nextInt(chars.length());
            password += chars.charAt(index);
        }
        System.out.println("Generated Password: " + password);
    }
}
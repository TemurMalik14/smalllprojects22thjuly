import java.util.Scanner;

public class project4 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your email: ");
        String email = input.nextLine();
        int index = email.indexOf('@');
        String name = email.substring(0, index);
        String domain = email.substring(index + 1);
        System.out.println("Username: " + name);
        System.out.println("Domain: " + domain);
        System.out.println("@ index: " + index);
        System.out.println("Uppercase: " + email.toUpperCase());
        System.out.println("Lowercase: " + email.toLowerCase());

    }
}

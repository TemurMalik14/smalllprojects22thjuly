import java.util.Scanner;

public class project2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your username: ");
        String username = input.nextLine();
        System.out.print("Enter your password: ");
        String password = input.nextLine();
        username = username.trim();
        System.out.println(username.trim());
        System.out.println("  ");
        System.out.println(username.toLowerCase());
        System.out.println("  ");
        System.out.print("Enter your role: ");

        String role = input.nextLine();
        role = role.toUpperCase();
        char allusername = role.charAt(0);
        if (allusername == 'A') {
            System.out.println("Admin");
        } else if (allusername == 'U') {
            System.out.println("User");
        } else {
            System.out.println("Not recognized role");

        }
        //String paswword = "Java";
        System.out.println(password.length());
        if (password.length() >= 8) {
            System.out.println("Password qabul qilindi");
        } else {
            System.out.println("Password Juda qisqa");
        }
        System.out.println(username);

        System.out.println(password);


        }
    }

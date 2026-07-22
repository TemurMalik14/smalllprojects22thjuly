import java.util.Scanner;

//import static jdk.javadoc.internal.doclets.formats.html.markup.HtmlStyles.index;

public class project1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Enter your surname: ");
        String surname = input.nextLine();
        System.out.print("Enter your student id: ");
        String studentid = input.nextLine();
        //  String E = input.nextLine();
        //  String M = input.nextLine();
        //  String H = input.nextLine();
        System.out.print("enter your email: ");
        String email = input.nextLine();
        System.out.print("enter your phone number: ");
        String phone_number = input.nextLine();
        System.out.print("enter your parol: ");
        String parol = input.nextLine();

        String paswword = "Java";
        System.out.println(parol.length());
        if (parol.length() >= 8) {
            System.out.println("Password qabul qilindi");
        } else {
            System.out.println("Password Juda qisqa");
        }
        name = name.trim();
        System.out.println(name.trim());
        System.out.println("  ");
        String fullname = surname.concat(name);
        System.out.println(name.toUpperCase());
        System.out.println("  ");
        System.out.println(email.toLowerCase());
        System.out.println("  ");
        char facultyid = studentid.charAt(0);
        if(facultyid == 'E') {                                    //  if (studentid.contains("E")) {
            System.out.println("Engineering");                                  // System.out.print("Enginering");
        }else if(facultyid == 'M') {                                  //  } else if (studentid.contains("M")) {
            System.out.println("Management");                             //     System.out.print("Managment");
        }else if(facultyid == 'H'){                                //} else if (studentid.contains("H")) {
            System.out.println("Humanities");                           //  System.out.print("Humanities");
        } else {
                System.out.println("Theres no matching faculities");
        }
        int inside = email.indexOf("@");
        String username = email.substring(0, inside);
        String anqara = email.substring(inside + 1);
        System.out.println("@ is at : " + inside+"place");
        phone_number = phone_number.replace("+998", "0");
        System.out.println(name);
        System.out.println(surname);
        System.out.println(studentid);
        System.out.println(email);
        System.out.println(phone_number);
        System.out.println(parol);

    }
}


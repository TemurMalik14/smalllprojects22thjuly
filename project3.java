import java.util.Scanner;

public class project3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your book's name: ");
        String book = input.nextLine();
        System.out.println(book.length());
        char firstChar = book.charAt(0);
        char lastChar = book.charAt(book.length() - 1);
        System.out.println(book.toLowerCase());
        String letter=book.substring(5, 16);
        System.out.println(letter);
        String bookc = book.replace("Java", "C++");
        System.out.println(" "+bookc);

        //  System.out.print("Enter your student id: ");
        //String id = input.nextLine();
        //char facultyid = id.charAt(0);
        //if(facultyid == 'S') {                                    //  if (studentid.contains("S")) {
         //   System.out.println("Software Engineering");                                  // System.out.print("Software Enginering");
        //}else if(facultyid == 'C') {                                  //  } else if (studentid.contains("C")) {
          //  System.out.println("Cybersecurity");                             //     System.out.print("Cybersecurity");
        //}else if(facultyid == 'B'){                                //} else if (studentid.contains("B")) {
          //  System.out.println("Business");                           //  System.out.print("Business");
        //} else {
          //  System.out.println("Theres no matching faculities");
        //}
        //System.out.print("enter your email: ");
        //String email = input.nextLine();
        //int inside = email.indexOf("@");
        //String username = email.substring(0, inside);
        //String anqara = email.substring(inside + 1);
       // System.out.print("Enter your phone number: ");
        //String phone_number = input.nextLine();
        //phone_number = phone_number.replace("+998", "0");
        //System.out.println(id);
        //System.out.println(email);
        //System.out.println(phone_number);
        System.out.println(letter);
    }
}

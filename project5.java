import java.util.Scanner;

public class project5 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your car's series number: ");
        String set = input.nextLine();

        set = set.toUpperCase();
        String region=set.substring(0,2);
        char letter = set.charAt(2);
        String numb = set.substring(3,6);
        String series = set.substring(6);
        System.out.println("region : " + region);
        System.out.println("letter : " + letter);
        System.out.println("number : " +numb);
        System.out.println("series : " + series);
    }
}

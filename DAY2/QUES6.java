import java.util.Scanner;

public class QUES6 {
    public static void main (String [] args ){
        Scanner sc = new Scanner(System.in);

        char c = sc.next().charAt(0);

        if ((c >= 'a' && c <= 'z' ) || (c >= 'A' && c <= 'Z') ) {
            System.out.println("IT IS A ALPHABET"); }

        else {
                System.out.println("IT IS NOT AN ALPHABET");
            }

        }
         


        

    
}
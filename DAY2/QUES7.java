import java.util.Scanner;

public class QUES7 {
    public static void main (String [] args) {

        Scanner sc = new Scanner(System.in);
       
        
       


        System.out.println("Enter first number");
        int a = sc.nextInt();

        System.out.println("ENTER SECOND NUMBER");
        int b = sc.nextInt();

        System.out.println("ENTER THIRD NUMBER");
        int c = sc.nextInt();

        if (a>b && a >c) {

            System.out.println("FIRST NUMBER IS GREATER "+a);

        }

        if (b>a && b>c) {

            System.out.println("SECOND NUMBER IS GREATER"+b);

        }
        else {
            System.out.println("THIRD NUMBER IS GREATER"+c);
        }





    }
}
import java.util.Scanner;

public class QUES10 {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER FIRST NUMBER");
        int a = sc.nextInt();

        System.out.println("ENTER SECOND NUMBER");
        int b = sc.nextInt();

        System.out.println("Enter THIRD NUMBER");
        int c = sc.nextInt();

        if ( a < b && a < c) {
            System.out.println("FIRST NUMBER IS SMALLEST  "+a);
        }
        else if ( b < a && b < c) {
            System.out.println("SECOND NUMBER IS SMALLEST" +b);

        }
        else {
            System.out.println("THIRD NUMBER IS SMALLEST"+c);
        }
    }
}
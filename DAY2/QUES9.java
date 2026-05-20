import java.util.Scanner;

public class QUES9 {
    public static void main ( String [] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter cost price");
        int c = sc.nextInt();

        System.out.print("Enter Selling price");
        int s = sc.nextInt();

        if ( c > s) {
            int a= c - s;

            System.out.println("you have loss of "+a);
        }
        if ( s > c) {
            int k = s - c;
            System.out.println("YOU HAVE PROFIT OF "+k);

        }
        else {
            System.out.println("NO PROFIT NOR LOSS");
        }
    }
}
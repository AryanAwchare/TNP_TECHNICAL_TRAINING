package DAY3;
import java.util.Scanner;
public class q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, rev, rem;
        System.out.println("ENTER DIGITS");
        n = sc.nextInt();
        rev = 0;
        while(n>0) {
            rem = n%10;
            rev= rev*10+rem;
            n=n/10;
        }
        System.out.println(rev);

    }
}

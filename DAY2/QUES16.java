import java.util.Scanner;

public class QUES16 {
    public static void main ( String [] args) { 
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER CHARACTER");

        char ch = sc.next().charAt(0);

        switch (ch) {
            case 'A':
                System.out.println("EXCELLENT");
                break;
            case 'B' :
                System.out.println("GOOD");
                break;
            case 'C' :
                System.out.println("AVERAGE");
                break;
            case 'D' :
                System.out.println("POOR");
                break;
            case 'F':
                System.out.println("FAIL");
                break;

            default :
                System.out.println("invalid input");
                

            


        
        }
    }
}
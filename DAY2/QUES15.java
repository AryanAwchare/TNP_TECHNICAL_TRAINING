import java.util.Scanner;

public class QUES15 {
    public static void main ( String [] args) {
        Scanner sc = new Scanner(System.in);

        int a,b;
        System.out.println("ENTER FIRST NUMBER");
        a = sc.nextInt();

        System.out.println("ENTER SECOND NUMBER");
        b = sc.nextInt();

        int op;
        System.out.println("ENTER THE OPEREATION NO");
        op = sc.nextInt();


        switch (op) {
            case 1:
                System.out.print(a+b+"  THIS IS THE ADDITION");
                
                break;
            case 2:
                System.out.print(a-b+"  THIS IS THE SUBTRACTION");
                
                break;
            case 3:
                System.out.print(a*b+"  THIS IS THE MULTIPLICATION");
                
                break;
        
            case 4:
                System.out.print(a/b+"  THIS IS THE DIVISION");
                
                break;
        
            default:
                System.out.println("INVALID CHOICE");
        }

    }
    
}

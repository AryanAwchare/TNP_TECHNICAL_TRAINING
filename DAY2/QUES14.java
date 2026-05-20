import java.util.Scanner;

public class QUES14 {
    public static void main ( String [] args) {
        Scanner sc = new Scanner(System.in);
        int sales ;
        double commission;
        System.out.println("ENTER SALES");
        sales = sc.nextInt();

        if (sales > 10000) {

            commission = sales*0.10;
            System.out.println("YOU GET COMMISSION OF "+commission);

        }
        else if (sales>= 5000 && sales <= 10000){
            commission= sales*0.05;
            System.out.println("YOU GET COMMISSION OF "+commission);

        }
        else {
            commission= sales*0.02;
            System.out.println("YOU GET COMMISSION OF "+commission);
        }
        }
        
    
}

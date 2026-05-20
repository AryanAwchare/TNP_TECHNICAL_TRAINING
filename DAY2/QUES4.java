import java.util.Scanner;

public class QUES4 {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number");
        int n = sc.nextInt();
        int sum = 0;
        int squr= n*n;

        while(squr!=0){

            int last_digt =squr%10;
            sum= sum + last_digt;

            squr= squr/10;
            
        }

        System.out.println(sum);

        if(n == sum)
        {
            System.out.println("num is neon");
        }
        else{
            System.out.println("num is not neon");
        }
        


    }
    
}
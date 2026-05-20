import java.util.Scanner;

public class QUES5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int digit=0;
        int reverse=0;
int temp=a;
        while(temp != 0){
            
            reverse= reverse*10+temp%10;
            temp=temp/10;

        }

       if(a==reverse)
       {
        System.out.println("palindrome");
       }
       else{
        System.out.println("not palindrome");
       }


        
    }

}
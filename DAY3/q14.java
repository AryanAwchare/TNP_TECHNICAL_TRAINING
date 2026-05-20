package DAY3;
//Q14. Write a java program to check whether a number is palindrome or not

import java.util.Scanner;

public class q14 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        int n, temp;
        System.out.println("ENTER THE NUMBER");
        n=sc.nextInt();
        temp=n;
        int k, d;
        d=0;

        
        while(n>0){
            k=n%10;
            d=d*10+k;
            n=n/10;

            
        }
        if (temp == d){
            System.out.println("PALINDROME");
        }
        else{
            System.out.println("NOT PALINDROME");
        }
    }
    
}

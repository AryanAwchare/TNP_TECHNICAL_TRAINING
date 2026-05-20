import java.util.Scanner;

public class QUES12 {
    public static void main ( String [] args) {
        Scanner sc = new Scanner(System.in);
        int amount , notes , sum=0;
        System.out.println("ENTER AMOUNT"); 
        amount = sc.nextInt();
        
        

        notes = amount/500;
        sum= sum + amount;
        System.out.println("500 notes are "+notes);
        amount = amount-notes*500;

        notes = amount/200;
        sum= sum +notes;
        System.out.println("200 notes are "+notes);
        amount = amount-notes*200;

        notes = amount/100;
        sum= sum +notes;
        System.out.println("100 notes are "+notes);
        amount = amount-notes*100;


        notes = amount/50;
        sum= sum +notes;
        System.out.println("50 notes are "+notes);
        amount= amount - notes*50;

        notes = amount/20;
        sum= sum +notes;
        System.out.println("20 notes are "+notes);
        amount= amount - notes*20;

        notes = amount/10;
        sum= sum +notes;
        System.out.println("10 notes are "+notes);
        amount= amount - notes*10;

        notes = amount/5;
        sum= sum +notes;
        System.out.println("5 notes are "+notes);
        amount= amount - notes*5;

        notes = amount/2;
        sum= sum +notes;
        System.out.println("2 notes are "+notes);
        amount= amount - notes*2;

        notes = amount/1;
        sum= sum +notes;
        System.out.println("1 notes are "+notes);


        



    }
}

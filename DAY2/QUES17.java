import java.util.Scanner;

public class QUES17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int day;

        System.out.print("enter the day no ");
        day = sc.nextInt();

        switch (day){
            case 1:
                System.out.println("monday");
                break;
            case 2 :
                System.out.println("tuesday");
                break;
            case 3 :
                System.out.println("wednesday");
                break;
            case 4: 
                System.out.println("thursday");
                break;
            case 5:
                System.out.println("friday");
                break;
            case 6:
                System.out.println("saturday");
                break;

            case 7:
                System.out.println("sunday");
                break;
            default:
                System.out.println("invalid input");
            
                


        }

        if ( day >= 1 && day <= 5){
            System.out.println("IT IS WEEKDAY");
        }
        else{
            System.out.println("IT IS WEEKEND");
        }
         
    }    
}

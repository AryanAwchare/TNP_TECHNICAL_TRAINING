

public class QUES1 {
    public static void main(String[] args) {

       int a= 123;
       int rev=0;
    
       rev=rev*10+(a%10);
       a=a/10;
       System.out.println(rev);

       rev=rev*10+(a%10);
       a=a/10;
       System.out.println(rev);

       rev=rev*10+(a%10);
       a=a/10;

       System.out.println(rev);



        
    }
}

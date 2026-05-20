package DAY3;

public class q11 {
    public static void main ( String [] args) {

        int n = 123;
        int sum = 0;
        int i = 0;
        int d=0;
        while(n>0){
            sum = n%10;
           n=n/10;
           d= d+ sum;      
        }
System.out.println(d);
    }
    
}

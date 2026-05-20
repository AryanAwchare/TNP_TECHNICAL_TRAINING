package DAY3;

public class q10 {
    public static void main (String [] args) {
        int n = 123456;
        int i ;
        int count;
        count = 0;
        i=0;

        while(n>0) {
            count++;
            n=n/10;
            
        } 
        System.out.println(count);
    }
}

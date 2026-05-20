package DAY3;
    import java.util.Scanner;

    public class q9{   
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            int i,n;
            System.out.println("ENTER THE NUMBER FOR TABLES");
            n=sc.nextInt();
            i=1;
            int mult=0;
            int k = 10;

            while(i<=k){
                mult = i*n;
                System.out.println(n+"*"+i+"="+mult);
                i++;

            }

            
        }

    }
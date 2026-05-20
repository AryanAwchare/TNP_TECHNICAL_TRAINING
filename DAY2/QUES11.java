public class    QUES11{
    public static void main ( String [] args) {
        int a = 82;
        char grade= (a>90)?'A':(a<=89 && a >= 80)?'B':(a<=79 && a>70)?'C':'F';
        System.out.println("your grade is "+grade);
    }
}
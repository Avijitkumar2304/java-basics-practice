
import java.util.Scanner;
public class Average {
    public static void avg(float n){
        System.out.println("The avg is "+ (n+1)/2);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your number");
        float n=input.nextFloat();
        avg(n);
    }
}

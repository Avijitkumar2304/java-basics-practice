import java.util.Scanner;
public class CompoundInterest {
public static void main(String[] args){
    Scanner input=new Scanner(System.in);
        System.out.println("Enter your numbers");
        int a=input.nextInt();
        int b =input.nextInt();
        int c=input.nextInt();

        int max = (a>b && a>c)?a:(b>c)?b:c;
        System.out.println("Your Maximum is "+ max);
}
    
}
import java.util.Scanner;
public class LCMofTwo{
    public static void main(String[] args){
        Scanner input= new Scanner( System.in);
        System.out.println("Enter your numbers ");// assuming num1>num2
        int num1= input.nextInt();
        int num2=input.nextInt();
        int i=2;
        int a=num1;
        while(a%num2!=0){
            a=num1*i;
            i++;
           
        }
        System.out.println("The LCM of the two numbers is "+ a);
    }
}

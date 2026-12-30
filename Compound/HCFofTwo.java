import java.util.Scanner;
public class HCFofTwo {

    public static void main(String[] args){
        Scanner input= new Scanner( System.in);
        System.out.println("Enter your numbers ");// assuming num1>num2
        int num1= input.nextInt();
        int num2=input.nextInt();
       
        int a= Math.min(num2,num1);
        while(num1%a!=0 || num2%a!=0){
           a--;
        }
        System.out.println("The HCF of the two numbers is "+ a);
    }
}

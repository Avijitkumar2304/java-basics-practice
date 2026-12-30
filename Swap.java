import java.util.Scanner;
public class Swap{
        public static void main(String[] args){
            Scanner input=new Scanner(System.in);
        System.out.println("Good \"morning\"");
        System.out.println("Enter first number : ");
        int a= input.nextInt();
        System.out.println("Enter second number : ");
        int b= input.nextInt();

        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("Your number swapped "+"\n"+ "a= "+ a +"\n"+ "b= "+ b );
        System.out.println(a/b*a);
        }
    }

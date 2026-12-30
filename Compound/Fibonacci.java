import java.util.Scanner;
public class Fibonacci {
    public static void main(String[] args) {
        System.out.println("Enter your number ");
        Scanner input=new Scanner(System.in);
        int n= input.nextInt();
        for(int i=0;i<=n;i++){
            System.out.print(" "+fib(i));
        }
        }

    
    public static int fib(int num){
    if(num==0)
        return 0;
    else if(num==1)
        return 1;
    
        return fib(num-1)+fib(num-2);

    }
   

}

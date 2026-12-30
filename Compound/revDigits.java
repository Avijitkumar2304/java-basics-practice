import java.util.Scanner;
public class revDigits {
    public static void main(String[] args){
        System.out.println("Enter your number");
        Scanner input=new Scanner(System.in);
        int num= input.nextInt();
        System.out.println("The reverse of this number is "+ Rev(num));
    }
    public static int Rev(int num){
        int a=0;
        while(num>0){
            a=a*10+num%10;
            num/=10;
        }
        return a;
    }
}

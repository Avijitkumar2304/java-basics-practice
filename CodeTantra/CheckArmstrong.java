import java.util.Scanner;
public class CheckArmstrong {
    public static void main(String[] args) {
        System.out.println("enter your number");
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        if(Armstrong(num))
            System.out.println("Given number is Armstrong");
        else 
            System.out.println("Given number is not armstrong");
    }
    public static boolean Armstrong(int num){
        int a=num;
        int b=a;
        int count=0;
        while(num>0){
        num/=10;
        count++;
        }
        int sum=0;
        while(a>0){
        sum+=(int)Math.pow(a%10,count);
        a/=10;
        }
        if(sum == b)
            return true;

        return false;
    }
}

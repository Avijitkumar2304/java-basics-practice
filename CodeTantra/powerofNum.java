import java.util.Scanner;
public class powerofNum {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the number");
        int num;
        int answer=1;
        num=input.nextInt();
        System.out.println("Enter the power ");
        int power=input.nextInt();
          int m =power;
        while(power>0){
        answer*=num;
        power--;
        }
        System.out.println("The power of "+ num +" to the "+ m +" is "+ answer);
    }
}
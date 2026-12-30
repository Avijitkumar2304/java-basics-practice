import java.util.Scanner;
public class OddSum {
    public static void main(String[] args){
        System.out.println("Enter your number");
        Scanner input= new Scanner(System.in);
        int num= input.nextInt();
        int sum=0;
        while(num>=1){
            if(num%2!=0)
            sum+=num;
        
        num--;


        }
        System.out.println(sum);

    }
    
}

import java.util.Scanner;
public class operators{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        
        System.out.println("Enter principle");
        int P=input.nextInt();
        System.out.println("Enter rate");
        double R=input.nextDouble();
        System.out.println("Enter Time");
        int T=input.nextInt();
        System.out.println("Interest = "+ (P*R*T)/100);
    }
}
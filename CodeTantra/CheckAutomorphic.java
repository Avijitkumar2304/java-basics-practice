
import java.util.Scanner;
public class CheckAutomorphic {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your Number");
        int n=input.nextInt();
        double c=0;
        int temp=n;
        int s=n*n;
        while(n>0){
            c++;
            n/=10;
        }
        if(s%(Math.pow(10,c))==temp)
            System.out.println("Automorphic");
        else
            System.out.println("Not Automorphic");
    }
}

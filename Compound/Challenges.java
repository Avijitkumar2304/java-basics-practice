import java.util.Scanner;
public class Challenges{
    public static void main(String[] args){
        System.out.println("Enter your number");
        Scanner input= new Scanner(System.in);
        int num= input.nextInt();
        int i=1;
        while(i<=10){
            System.out.println(num*i);
            i++;
        }
    }
}

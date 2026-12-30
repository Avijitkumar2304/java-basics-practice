
import java.util.Scanner;
public class Print1ton {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter N");
        int n;
        n=input.nextInt();
        for(int i=1;i<=n;i++){
            System.out.println(i);
            System.out.println();
        }
    }
}

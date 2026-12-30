import java.util.Scanner;
public class PrintEven{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter N");
        int n;
        n=input.nextInt();
        int m;
        m=input.nextInt();
        for(int i=n;i<m;i++){
            if(i%2==0)
            System.out.println(i);
         
        }
    }
}

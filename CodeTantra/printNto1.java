import java.util.Scanner;
public class printNto1{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter N");
        int n;
        n=input.nextInt();
        for(int i=n;i>0;i--){
            System.out.println(i);
            System.out.println();
        }
    }
}

import java.util.Scanner;
public class revRightT{

    public static void main(String[] args) {
        
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the size ");
        int n=input.nextInt();
        
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* " );
            }
            System.out.println();
        }
    }
}



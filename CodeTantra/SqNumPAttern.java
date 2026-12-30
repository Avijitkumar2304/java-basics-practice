import java.util.Scanner;
public class SqNumPAttern{

    public static void main(String[] args) {
        
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the no. of rows");
        int n=input.nextInt();
        System.out.println("Enter the no. of coulmns");
        int m=input.nextInt();

        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                System.out.print(i+" " );
            }
            System.out.println();
        }
    }
}

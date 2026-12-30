import java.util.Scanner;
public class Squarepattern {

    public static void main(String[] args) {
        
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the no. of rows");
        int n=input.nextInt();
        System.out.println("Enter the no. of coulmns");
        int m=input.nextInt();

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
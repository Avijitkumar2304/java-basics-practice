import java.util.Scanner;
public class LhPyramid {
    public static void main(String[] args) {
        System.out.println("Enter your size");
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        Pyramid(n);
    }
    public static void Pyramid(int num){
        for(int i=0;i<num;i++){
            for(int j=0;j<num;j++){
                if(i+j>=num-1)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
}

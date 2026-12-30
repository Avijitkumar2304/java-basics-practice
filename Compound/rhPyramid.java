import java.util.Scanner;
public class rhPyramid {
    public static void main(String[] args) {
        System.out.println("Enter your size");
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        makePyramid(n);

    }
    public static void makePyramid(int num){
    for(int i=0;i<num;i++){
        for(int j=0;j<=i;j++){
            System.out.print("* ");
        }
        System.out.println();
    }
    }
}

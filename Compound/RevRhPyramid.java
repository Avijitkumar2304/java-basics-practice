import java.util.Scanner;
public class RevRhPyramid {
    public static void main(String[] args) {
        System.out.println("Enter your size");
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        Pyramid(n);
    }
    public static void Pyramid(int num){
        for(int i=0;i<num;i++){
            for(int j=0;j<num-i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

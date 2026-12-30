import java.util.Scanner;
public class DiagonalSum {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the size of your Array");
        int row=input.nextInt();
        int column=row;
        int sum=0;
        System.out.println("Enter your array elements");
        int[][] arr=new int[row][column];
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                arr[i][j]=input.nextInt();
            }
        }
        System.out.println("Your array is ");
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
              System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
         sum=sum(row,column,arr,sum);
        System.out.println("The sum of diagonal elements is "+sum);
        

    }

    public static int sum(int row,int column,int[][] arr,int sum){
            for(int i=0;i<row;i++){
                for(int j=0;j<column;j++){
                    if(i==j||(i+j)==row-1)
                        sum+=arr[i][j];
                }
            }
            return sum;
    }
}

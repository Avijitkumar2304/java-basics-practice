import java.util.Scanner;
public class searchIn2D {
     public static void main(String[] args) {
        System.out.println("Enter the no. of rows and columns");
        Scanner input=new Scanner(System.in);
        int row=input.nextInt();
        int column=input.nextInt();
        int[][] arr=new int[row][column];
        System.out.println("Enter the elements of your array");
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                arr[i][j]=input.nextInt();
            }
        }
        System.out.println("Enter your target");
        int target= input.nextInt();
        if(search2D(row,column,target,arr))
            System.out.println("Element found");
        else
            System.out.println("Element does not exist");

        }

        public static boolean search2D(int row,int column,int target,int[][] array){
            for(int i=0;i<row;i++){
                for(int j=0;j<column;j++){
                    if(array[i][j]==target)
                        return true;
                }
            }
            return false;

        }
}

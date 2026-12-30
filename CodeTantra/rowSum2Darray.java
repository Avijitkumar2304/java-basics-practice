import java.util.Scanner;
public class rowSum2Darray {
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
                sum+=arr[i][j];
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
                int sum=0;
                for(int j=0;j<column;j++){
                       sum+=arr[i][j];
        
                    
                }
                 System.out.println("The sum of row "+ (i+1 )+ " is " + sum);
        }
            }
        }
    }
        



    

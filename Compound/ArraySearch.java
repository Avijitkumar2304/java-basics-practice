import java.util.Scanner;
public class ArraySearch {
    public static void main(String[] args) {
        System.out.println("Enter the size of array");
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();

        int[] arr=new int[n];
        System.out.println("Enter array elements");
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        System.out.println("Enter your target");
        int target=input.nextInt();
        if(search(arr,target,n))
            System.out.println("Target was found");
        else
            System.out.println("Target not found");
    }
    public static boolean search(int[] arr, int target,int n){
        for(int i=0;i<n;i++){
            if(arr[i]==target)
                return true;
        }
        return false;
    }
}

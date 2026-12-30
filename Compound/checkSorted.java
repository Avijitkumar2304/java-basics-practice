import java.util.Scanner;
public class checkSorted {
    public static void main(String[] args) {
        System.out.println("Enter the size of your array");
        Scanner input=new Scanner(System.in);
        int size=input.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter the array elements");
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        }
        if(CheckSort(arr,size))
            System.out.println("Array is sorted");
        else
            System.out.println("Array is not sorted ");
    }

    public static boolean CheckSort(int[] arr, int size){
        for(int i=0; i<size-1;i++){
            if(arr[i+1]<arr[i])
                return false;
        }
        return true;
    }
}

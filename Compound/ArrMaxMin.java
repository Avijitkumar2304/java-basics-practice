import java.util.Scanner;
public class ArrMaxMin {
    public static void main(String[] args) {
        System.out.println("Enter your array size");
        Scanner input=new Scanner(System.in);
        int size=input.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter your array elements");
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        }
        System.out.println("The maximum of the array is "+ max(arr,size)+ " and the minimum is "+ min(arr,size));
    }
    public static int max(int[] arr, int size){
    int max=arr[0];
    for(int i=0;i<size;i++){
        if(arr[i]>max)
            max=arr[i];
    }
       return max; 
    }

    public static int min(int[] arr, int size){
        int min = arr[0];
         for(int i=0;i<size;i++){
        if(arr[i]<min)
            min=arr[i];
    }
       return min; 
    }

}

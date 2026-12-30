import java.util.Scanner;
public class revArray {
    public static void main(String[] args) {
        System.out.println("Enter the array size");
        Scanner input=new Scanner(System.in);
        int size=input.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter your array elements");
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        }
        reverse(arr,size);
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }

    }
    public static int[] reverse(int[] arr,int size){
        int i=0;
        int j=size-1;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        return arr;
    }
}

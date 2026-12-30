import java.util.Scanner;
public class swapArrayK {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your array size");
        int n=input.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter your array elements");
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        System.out.println("Enter k value");
        int k=input.nextInt();
        for(int j=0;j<k;j++){
        int temp=arr[0];
        for (int i= 0; i<arr.length-1; i++) {
            arr[i]=arr[i+1];
        }
        arr[arr.length-1]=temp;
    }
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
    }
    }
}


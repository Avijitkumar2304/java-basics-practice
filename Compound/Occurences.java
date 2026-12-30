import java.util.Scanner;
public class Occurences{
    public static void main(String[] args) {
        System.out.println("Enter the size of ur array");
        Scanner input=new Scanner(System.in);
        int size=input.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter the array elements");
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        }
        System.out.println("Enter target");
        int target=input.nextInt();
        System.out.println("The number of occurences of "+ target +" is "+ Occurence(arr,target,size));

    }
    public static int Occurence(int[] arr, int target,int size){
        int count=0;
        for(int i=0;i<size;i++){
            if(arr[i]==target)
                count++;
        }
        return count;
    }
}
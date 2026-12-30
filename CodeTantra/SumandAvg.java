import java.util.Scanner;
public class SumandAvg {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter size of ur array");
        int size=input.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter elements of array");
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        }
        System.out.println("The sum of array is "+sum(arr,size)+ " and the average is "+ Avg(arr,size));

    }
    public static int sum(int[] arr,int size){
        int sum=0;
        int pro=1;
        for(int i=0;i<size;i++){
            sum+=arr[i];
            pro*=arr[i];
        }
        System.out.println("The product of the array is "+ pro);
        return sum;
    }
    public static double Avg(int[] arr,int size){
        int sum=0;
        for(int i=0;i<size;i++){
        sum+=arr[i];
        }
       double avg=(double)sum/size;
        return avg;
    }
    
}

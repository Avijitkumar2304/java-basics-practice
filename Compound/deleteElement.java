import java.util.Scanner;
public class deleteElement {
    public static void main(String[] args) {
        System.out.println("Enter size of your array");
        Scanner input=new Scanner(System.in);
        int size=input.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter your array elements");
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        }
        System.out.println("Enter target to delete");
        int target=input.nextInt();
        int[] newarr=new int[size-1];
        deleteElement(arr,newarr,size,target);
        for(int i=0;i<size-1;i++){
            System.out.print(newarr[i]+" ");
        }
    }

    public static int[] deleteElement(int[] arr,int[] newarr,int size,int target){
        
        for(int i=0,j=0;i<size;i++){
            if(arr[i]==target)
                continue;
            
            newarr[j]=arr[i];
            j++;
        }
        return newarr;
    }
}

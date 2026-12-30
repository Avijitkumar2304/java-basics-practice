import java.util.Scanner;
public class arrPalindrome {
    public static void main(String[] args) {
        System.out.println("Enter size of your array");
        Scanner input=new Scanner(System.in);
        int size=input.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter elements of your array");
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        }
        if(checkPalindrome(arr,size))
            System.out.println("Array is Palindrome");
        else
             System.out.println("Array is not Palindrome");
    }
    public static boolean checkPalindrome(int[] arr,int size){
        int i=0;
        int j=size-1;
        while(i<j){
            if(arr[i]!=arr[j])
                return false;
            i++;
            j--;
        }
        return true;
    }
}

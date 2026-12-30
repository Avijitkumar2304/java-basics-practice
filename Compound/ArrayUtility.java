import java.util.Scanner;
public class ArrayUtility {
    public static int[] inputarray(){
    Scanner input=new Scanner(System.in);
    System.out.println("Enter your array size");
    int size=input.nextInt();
    int[] nums=new int[size];
    int i=0;
    while(i<size){
        System.out.println("Please enter element no "+ (i+1) + " :");
        nums[i]=input.nextInt();
        i++;
    }
    return nums;
    }
}


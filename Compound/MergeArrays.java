import java.util.Scanner ;

public class MergeArrays {
    public static void main(String[] args) {
       int[] numArray1=ArrayUtility.inputarray();
       int[] numArray2=ArrayUtility.inputarray();
       int[] finalArray=Array(numArray1,numArray2);
       System.out.println("Your Merged array elements are");
       for(int i=0;i<finalArray.length;i++){
        System.out.print(finalArray[i]+" ");
       }

    }
    public static int[] Array(int[] arr1,int[] arr2){
        int[] finalArray= new int[arr1.length + arr2.length];
       int i=0;
       int j=0;
       int k=0;

       while(i<arr1.length && j<arr2.length){
        if(arr1[i]<=arr2[j]){
            finalArray[k]=arr1[i];
            i++;
            
        }
        else{
            finalArray[k]=arr2[j];
            j++;
            
        }
        k++;
       }
       while(i<arr1.length){
         finalArray[k]=arr1[i];
            i++;
            k++;
       }

       while(j<arr2.length){
         finalArray[k]=arr2[j];
            j++;
            k++;
       }
       return finalArray;


    }
    
}

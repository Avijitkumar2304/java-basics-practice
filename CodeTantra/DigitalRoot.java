import java.util.Scanner;

public class DigitalRoot {
public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    System.out.println("Enter ur number");
    int n=input.nextInt();
    int temp=n;
   
    if(n<10)
        System.out.println("Digital root is "+ n);
    else
while(n>9){
    int sum=0;
   while(n>0){

     sum+=n%10;
     n=n/10;
    }
    n=sum;
}
    System.out.println("The digital root is "+ n);
}
}

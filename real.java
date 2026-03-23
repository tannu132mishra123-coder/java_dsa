
import java.util.Scanner;
public class real {
    public static void main(String[] args) {
        System.out.print("Enter a number : ");
        Scanner sc = new Scanner(System.in);
        double num = sc.nextDouble();
        int r=(int)num;
     if(num-r==0){
        System.out.print("integer number");

     }else {
        System.out.print("real number");
     }
      
    }}


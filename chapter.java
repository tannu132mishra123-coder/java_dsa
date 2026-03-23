import java.util.Scanner;
public class chapter{
    public  static void main(String[] args){
        Scanner Sc = new Scanner (System.in);
        System.out.print("enter a number :  ");
        int num = Sc.nextInt();
        if(num%2==0){
            System.out.println("Even number");
        }
        else{
            System.out.println("odd number");
        }
    }
}
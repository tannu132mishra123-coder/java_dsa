import java.util.Scanner;
public class divisibleBy5 {
    public static void main(String[] args){
        System.out.print("enter a number :  ");
     Scanner Sc = new Scanner(System.in);
     int num =Sc.nextInt();
     if(num>=0){
        System.out.println(num);
     }else
     {
        num=(-1)*num;
        System.out.println(num);
     }
    }
}

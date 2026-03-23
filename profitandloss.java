
import java.util.Scanner;

public class profitandloss {
    public static void main(String[] args){
 Scanner sc= new Scanner(System.in);
 System.out.print("Enter the cost price : ");
 int cost = sc.nextInt();
 System.out.print("Enter the selling price : ");
 int sell= sc.nextInt();

 if(sell>cost){
    System.out.println("profit : "+(sell-cost));
 } else {
    System.out.println("loss : "+(cost-sell));

 }
    }
}

import java.util.Scanner;

public class Day25 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double quantity=sc.nextInt();
        double distance=sc.nextInt();
        if(quantity<=0||distance<=0)
        {
            System.out.println("Invalid input");
        }
        double fuel=(quantity/distance)*100;
        //1 km=0.6214 miles
        double miles=distance*0.6214;
        //1 liter=0.2642 gallons
        double gallons=quantity*0.2642;
        double fuel_US=miles/gallons;
        System.out.printf("%.2f",fuel);
        System.out.println();
        System.out.printf("%.2f",fuel_US);
        sc.close();
    }
}
/*
I/P:
liters:20
distance=150
O/P:
liters/100km
13.33
miles/gallons
17.64
*/